package com.tencent.tavkit.component;

import com.tencent.tav.asset.Asset;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tavkit.composition.TAVClip;
import com.tencent.tavkit.composition.resource.TAVAssetTrackResource;
import com.tencent.tavkit.composition.resource.TAVResource;
import com.tencent.tavkit.utils.TAVTimeUtil;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class TAVTimeEffectBuilder {
    private TAVClip clip;
    private TAVTimeEffect[] timeEffects;

    public static class TAVClipSegment {
        private TAVTimeEffect timeEffect;
        private CMTimeRange timeRange;

        private TAVClipSegment() {
        }
    }

    public TAVTimeEffectBuilder() {
    }

    private void addSegmentToChannel(TAVClip tAVClip, TAVClipSegment tAVClipSegment, List<TAVClip> list) {
        TAVClip tAVClipM298clone = tAVClip.m298clone();
        tAVClipM298clone.getResource().setSourceTimeRange(tAVClipSegment.timeRange);
        tAVClipM298clone.getResource().setScaledDuration(tAVClipSegment.timeRange.getDuration());
        list.add(tAVClipM298clone);
    }

    private void addSegmentToChannelWithTimeEffect(TAVClip tAVClip, TAVClipSegment tAVClipSegment, List<TAVClip> list) {
        TAVResource tAVResourceMo301clone;
        for (int i16 = 0; i16 < tAVClipSegment.timeEffect.getLoopCount(); i16++) {
            if (tAVClip.getResource() instanceof TAVAssetTrackResource) {
                Asset asset = ((TAVAssetTrackResource) tAVClip.getResource()).getAsset();
                if (tAVClipSegment.timeEffect.isFreeze()) {
                    tAVResourceMo301clone = new TAVAssetTrackResource(asset);
                    CMTime cMTime = new CMTime(1L, 30);
                    if (tAVClipSegment.timeEffect.isReverse()) {
                        tAVResourceMo301clone.setSourceTimeRange(new CMTimeRange(tAVClipSegment.timeRange.getEnd().sub(cMTime), cMTime));
                    } else {
                        tAVResourceMo301clone.setSourceTimeRange(new CMTimeRange(tAVClipSegment.timeRange.getStart(), cMTime));
                    }
                } else {
                    tAVResourceMo301clone = tAVClipSegment.timeEffect.isReverse() ? new TAVAssetTrackResource(asset) : new TAVAssetTrackResource(asset);
                    tAVResourceMo301clone.setSourceTimeRange(new CMTimeRange(tAVClipSegment.timeRange.getStart(), tAVClipSegment.timeEffect.getTimeRange().getDuration().divide(tAVClipSegment.timeEffect.getLoopCount())));
                }
            } else {
                tAVResourceMo301clone = tAVClip.getResource().mo301clone();
            }
            if (tAVClipSegment.timeEffect.getLoopCount() == 0) {
                tAVResourceMo301clone.setScaledDuration(tAVClipSegment.timeRange.getDuration());
            } else {
                tAVResourceMo301clone.setScaledDuration(tAVClipSegment.timeRange.getDuration().divide(tAVClipSegment.timeEffect.getLoopCount()));
            }
            if (tAVClipSegment.timeEffect.getScaledDuration().value > 0) {
                if (tAVClipSegment.timeEffect.getLoopCount() == 0) {
                    tAVResourceMo301clone.setScaledDuration(tAVClipSegment.timeEffect.getScaledDuration());
                } else {
                    tAVResourceMo301clone.setScaledDuration(tAVClipSegment.timeEffect.getScaledDuration().divide(tAVClipSegment.timeEffect.getLoopCount()));
                }
            }
            TAVClip tAVClipM298clone = tAVClip.m298clone();
            tAVClipM298clone.setResource(tAVResourceMo301clone);
            list.add(tAVClipM298clone);
        }
    }

    private List<TAVTimeEffect> availableTimeEffectsFromClip(TAVClip tAVClip) {
        boolean z16;
        if (this.timeEffects == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        TAVResource resource = tAVClip.getResource();
        for (TAVTimeEffect tAVTimeEffect : this.timeEffects) {
            CMTimeRange intersection = TAVTimeUtil.getIntersection(resource.getSourceTimeRange(), tAVTimeEffect.getTimeRange());
            if (intersection != null && intersection.getDuration().value > 0) {
                Iterator it = arrayList.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        z16 = false;
                        break;
                    }
                    CMTimeRange intersection2 = TAVTimeUtil.getIntersection(((TAVTimeEffect) it.next()).getTimeRange(), intersection);
                    if (intersection2 != null && intersection2.getDuration().value > 0) {
                        z16 = true;
                        break;
                    }
                }
                if (!z16) {
                    arrayList.add(tAVTimeEffect);
                }
            }
        }
        Collections.sort(arrayList, new Comparator<TAVTimeEffect>() { // from class: com.tencent.tavkit.component.TAVTimeEffectBuilder.1
            @Override // java.util.Comparator
            public int compare(TAVTimeEffect tAVTimeEffect2, TAVTimeEffect tAVTimeEffect3) {
                CMTime start = tAVTimeEffect2.getTimeRange().getStart();
                CMTime start2 = tAVTimeEffect3.getTimeRange().getStart();
                if (start.equalsTo(start2)) {
                    return 0;
                }
                return start.bigThan(start2) ? 1 : -1;
            }
        });
        return arrayList;
    }

    private void initChannelWithClip(TAVClip tAVClip, List<TAVClip> list) {
        for (TAVClipSegment tAVClipSegment : segmentsWithClip(tAVClip)) {
            if (tAVClipSegment.timeEffect == null) {
                addSegmentToChannel(tAVClip, tAVClipSegment, list);
            } else {
                addSegmentToChannelWithTimeEffect(tAVClip, tAVClipSegment, list);
            }
        }
    }

    private List<TAVClipSegment> segmentsWithClip(TAVClip tAVClip) {
        TAVResource resource = tAVClip.getResource();
        CMTime start = resource.getSourceTimeRange().getStart();
        ArrayList arrayList = new ArrayList();
        CMTime cMTimeTraverseTimeEffect = traverseTimeEffect(tAVClip, resource, arrayList, start);
        CMTime cMTimeSub = resource.getSourceTimeRange().getEnd().sub(cMTimeTraverseTimeEffect);
        if (cMTimeSub.value > 0) {
            TAVClipSegment tAVClipSegment = new TAVClipSegment();
            tAVClipSegment.timeRange = new CMTimeRange(cMTimeTraverseTimeEffect, cMTimeSub);
            arrayList.add(tAVClipSegment);
        }
        return arrayList;
    }

    private CMTime traverseTimeEffect(TAVClip tAVClip, TAVResource tAVResource, List<TAVClipSegment> list, CMTime cMTime) {
        List<TAVTimeEffect> listAvailableTimeEffectsFromClip = availableTimeEffectsFromClip(tAVClip);
        if (listAvailableTimeEffectsFromClip == null) {
            return cMTime;
        }
        for (TAVTimeEffect tAVTimeEffect : listAvailableTimeEffectsFromClip) {
            CMTime cMTimeSub = tAVTimeEffect.getTimeRange().getStart().sub(cMTime);
            if (cMTimeSub.value > 0) {
                TAVClipSegment tAVClipSegment = new TAVClipSegment();
                tAVClipSegment.timeRange = new CMTimeRange(cMTime, cMTimeSub);
                list.add(tAVClipSegment);
            }
            TAVClipSegment tAVClipSegment2 = new TAVClipSegment();
            tAVClipSegment2.timeRange = new CMTimeRange(tAVTimeEffect.getTimeRange().getStart().add(tAVResource.getSourceTimeRange().getStart()), tAVTimeEffect.getTimeRange().getDuration());
            tAVClipSegment2.timeEffect = tAVTimeEffect;
            list.add(tAVClipSegment2);
            cMTime = tAVClipSegment2.timeRange.getEnd();
        }
        return cMTime;
    }

    public List<TAVClip> build() {
        ArrayList arrayList = new ArrayList();
        CMTimeRange sourceTimeRange = this.clip.getResource().getSourceTimeRange();
        if (sourceTimeRange == null || sourceTimeRange.getDuration().value == 0) {
            return null;
        }
        initChannelWithClip(this.clip, arrayList);
        return arrayList;
    }

    public void setClip(TAVClip tAVClip) {
        this.clip = tAVClip;
    }

    public void setTimeEffects(TAVTimeEffect[] tAVTimeEffectArr) {
        this.timeEffects = tAVTimeEffectArr;
    }

    public TAVTimeEffectBuilder(TAVClip tAVClip, List<TAVTimeEffect> list) {
        this.clip = tAVClip;
        this.timeEffects = (TAVTimeEffect[]) list.toArray();
    }

    public TAVTimeEffectBuilder(TAVClip tAVClip, TAVTimeEffect... tAVTimeEffectArr) {
        this.clip = tAVClip;
        this.timeEffects = tAVTimeEffectArr;
    }
}
