package com.tencent.tavkit.composition.resource;

import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tavkit.ciimage.CIImage;
import java.util.HashMap;

/* loaded from: classes13.dex */
public class TAVImageResource extends TAVResource {
    private HashMap<Thread, CIImage> ciImageHashMap;
    private boolean emptyAudioTrack;
    private CIImage image;

    public TAVImageResource(CIImage cIImage, CMTime cMTime) {
        this(cIImage, cMTime, false);
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    public CIImage imageAtTime(CMTime cMTime, CGSize cGSize) {
        CMTime cMTime2 = this.scaledDuration;
        CMTime cMTime3 = CMTime.CMTimeZero;
        if (cMTime2.bigThan(cMTime3)) {
            if (cMTime.smallThan(cMTime3) || cMTime.bigThan(this.scaledDuration)) {
                return null;
            }
        } else if (!this.sourceTimeRange.containsTime(cMTime)) {
            return null;
        }
        if (this.image == null) {
            return null;
        }
        Thread threadCurrentThread = Thread.currentThread();
        CIImage cIImageSimpleClone = this.ciImageHashMap.get(threadCurrentThread);
        if (cIImageSimpleClone == null) {
            cIImageSimpleClone = this.image.simpleClone();
            this.ciImageHashMap.put(threadCurrentThread, cIImageSimpleClone);
        }
        cIImageSimpleClone.reset();
        return cIImageSimpleClone;
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    public TrackInfo trackInfoForType(int i16, int i17) {
        if (i16 == 1) {
            return newEmptyTrackInfo(i16, i17);
        }
        if (this.emptyAudioTrack && i16 == 2) {
            return newEmptyTrackInfo(i16, i17);
        }
        return null;
    }

    public TAVImageResource(CIImage cIImage, CMTime cMTime, boolean z16) {
        this.ciImageHashMap = new HashMap<>();
        this.image = cIImage;
        this.duration = cMTime;
        this.sourceTimeRange = new CMTimeRange(CMTime.CMTimeZero, cMTime);
        this.emptyAudioTrack = z16;
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    /* renamed from: clone */
    public TAVResource mo301clone() {
        TAVImageResource tAVImageResource = new TAVImageResource(this.image, this.duration.m291clone(), this.emptyAudioTrack);
        tAVImageResource.sourceTimeRange = this.sourceTimeRange.m292clone();
        tAVImageResource.scaledDuration = this.scaledDuration.m291clone();
        tAVImageResource.ciImageHashMap = this.ciImageHashMap;
        return tAVImageResource;
    }
}
