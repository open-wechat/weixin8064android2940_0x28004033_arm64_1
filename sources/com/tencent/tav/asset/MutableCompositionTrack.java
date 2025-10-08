package com.tencent.tav.asset;

import android.graphics.Matrix;
import android.text.TextUtils;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.coremedia.TimeUtil;
import com.tencent.tav.decoder.ImageDecoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class MutableCompositionTrack extends CompositionTrack {
    private String extendedLanguageTag;
    private String languageCode;

    public MutableCompositionTrack(int i16, int i17) {
        this.mediaType = i16;
        this.trackID = i17;
    }

    private int findSegmentIndexAt(CMTime cMTime, boolean z16) {
        boolean z17;
        CMTime end = CMTime.CMTimeZero;
        Iterator<CompositionTrackSegment> it = ((CompositionTrack) this).segments.iterator();
        boolean z18 = false;
        int i16 = 0;
        while (true) {
            z17 = true;
            if (!it.hasNext()) {
                break;
            }
            CompositionTrackSegment next = it.next();
            if (next.timeRange.containsTime(cMTime)) {
                z18 = true;
                break;
            }
            end = next.timeRange.getEnd();
            i16++;
        }
        if (z18 || !cMTime.equalsTo(end) || i16 <= 0 || !z16) {
            z17 = z18;
        } else {
            i16--;
        }
        if (z17) {
            return i16;
        }
        return -1;
    }

    private CMTime getSegmentStartCMTime(int i16) {
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (int i17 = 0; i17 < i16 && i17 < ((CompositionTrack) this).segments.size(); i17++) {
            cMTimeAdd = cMTimeAdd.add(((CompositionTrack) this).segments.get(i17).getScaleDuration());
        }
        return cMTimeAdd;
    }

    private long getSegmentStartTime(int i16) {
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (int i17 = 0; i17 < i16 && i17 < ((CompositionTrack) this).segments.size(); i17++) {
            cMTimeAdd = cMTimeAdd.add(((CompositionTrack) this).segments.get(i17).getScaleDuration());
        }
        return cMTimeAdd.getTimeUs();
    }

    private void insertSegment(CompositionTrackSegment compositionTrackSegment, int i16) {
        if (i16 >= 0) {
            ((CompositionTrack) this).segments.add(i16, compositionTrackSegment);
        } else {
            ((CompositionTrack) this).segments.add(compositionTrackSegment);
        }
        updateTimeRange();
    }

    private CompositionTrackSegment[] split(CompositionTrackSegment compositionTrackSegment, CMTime cMTime) {
        if (compositionTrackSegment == null || compositionTrackSegment.timeRange.getDuration().smallThan(cMTime)) {
            return null;
        }
        float timeUs = (cMTime.getTimeUs() * 1.0f) / compositionTrackSegment.timeRange.getDurationUs();
        CMTimeRange[] cMTimeRangeArrSplit = compositionTrackSegment.getTimeMapping().getTarget().split(timeUs);
        CMTimeRange[] cMTimeRangeArrSplit2 = compositionTrackSegment.getTimeMapping().getSource().split(timeUs);
        if (cMTimeRangeArrSplit == null || cMTimeRangeArrSplit2 == null) {
            return null;
        }
        CompositionTrackSegment compositionTrackSegment2 = new CompositionTrackSegment(compositionTrackSegment.getSourcePath(), compositionTrackSegment.getSourceTrackID(), cMTimeRangeArrSplit2[0], cMTimeRangeArrSplit[0], compositionTrackSegment.getSourceType());
        CompositionTrackSegment compositionTrackSegment3 = new CompositionTrackSegment(compositionTrackSegment.getSourcePath(), compositionTrackSegment.getSourceTrackID(), cMTimeRangeArrSplit2[1], cMTimeRangeArrSplit[1], compositionTrackSegment.getSourceType());
        compositionTrackSegment2.scaleDuration = cMTime;
        compositionTrackSegment3.scaleDuration = compositionTrackSegment.scaleDuration.sub(cMTime);
        return new CompositionTrackSegment[]{compositionTrackSegment2, compositionTrackSegment3};
    }

    private void updateSegmentStartTimeAfterInserted(CMTime cMTime, CMTimeRange cMTimeRange) {
        int iFindSegmentIndexAt = findSegmentIndexAt(cMTime, false);
        if (iFindSegmentIndexAt < 0 || iFindSegmentIndexAt >= ((CompositionTrack) this).segments.size()) {
            return;
        }
        while (true) {
            iFindSegmentIndexAt++;
            if (iFindSegmentIndexAt >= ((CompositionTrack) this).segments.size()) {
                return;
            }
            CompositionTrackSegment compositionTrackSegment = ((CompositionTrack) this).segments.get(iFindSegmentIndexAt);
            CMTimeRange target = compositionTrackSegment.getTimeMapping().getTarget();
            compositionTrackSegment.updateTargetTimeRange(new CMTimeRange(target.getStart().add(cMTimeRange.getDuration()), target.getDuration().m291clone()));
        }
    }

    private void updateSegmentsStartTimeAfterRemoved(CMTimeRange cMTimeRange) {
        int iFindSegmentIndexAt = findSegmentIndexAt(cMTimeRange.getStart(), false);
        if (iFindSegmentIndexAt < 0 || iFindSegmentIndexAt >= ((CompositionTrack) this).segments.size()) {
            return;
        }
        while (iFindSegmentIndexAt < ((CompositionTrack) this).segments.size()) {
            CompositionTrackSegment compositionTrackSegment = ((CompositionTrack) this).segments.get(iFindSegmentIndexAt);
            CMTimeRange target = compositionTrackSegment.getTimeMapping().getTarget();
            CMTime start = target.getStart();
            CMTime duration = cMTimeRange.getDuration();
            CMTime cMTime = CMTime.CMTimeOne;
            compositionTrackSegment.updateTargetTimeRange(new CMTimeRange(start.sub(duration.add(cMTime).add(cMTime)), target.getDuration().m291clone()));
            iFindSegmentIndexAt++;
        }
    }

    private void updateTimeRange() {
        List<CompositionTrackSegment> list = ((CompositionTrack) this).segments;
        if (list != null && list.size() > 0) {
            this.timeRange = new CMTimeRange(((CompositionTrack) this).segments.get(0).timeRange.getStart(), getDuration());
        } else {
            CMTime cMTime = CMTime.CMTimeZero;
            this.timeRange = new CMTimeRange(cMTime, cMTime);
        }
    }

    public void clipRangeAndRemoveOutRange(CMTimeRange cMTimeRange) {
        List<CompositionTrackSegment> list;
        if (cMTimeRange == null || cMTimeRange.getDuration().getTimeUs() <= 0 || (list = ((CompositionTrack) this).segments) == null || list.size() == 0) {
            return;
        }
        CMTime start = cMTimeRange.getStart();
        CMTime end = cMTimeRange.getEnd();
        int iFindSegmentIndexAt = findSegmentIndexAt(start, false);
        if (iFindSegmentIndexAt == -1) {
            return;
        }
        int iFindSegmentIndexAt2 = findSegmentIndexAt(end, false);
        if (iFindSegmentIndexAt2 == -1) {
            iFindSegmentIndexAt2 = ((CompositionTrack) this).segments.size() - 1;
        } else if (getSegmentStartTime(iFindSegmentIndexAt2) == end.getTimeUs()) {
            iFindSegmentIndexAt2--;
        }
        long segmentStartTime = getSegmentStartTime(iFindSegmentIndexAt);
        long segmentStartTime2 = getSegmentStartTime(iFindSegmentIndexAt2);
        CompositionTrackSegment compositionTrackSegment = ((CompositionTrack) this).segments.get(iFindSegmentIndexAt);
        CompositionTrackSegment compositionTrackSegment2 = ((CompositionTrack) this).segments.get(iFindSegmentIndexAt2);
        long timeUs = cMTimeRange.getEnd().getTimeUs() - segmentStartTime2;
        compositionTrackSegment2.timeRange = new CMTimeRange(compositionTrackSegment2.timeRange.getStart(), TimeUtil.us2CMTime((long) (timeUs * (compositionTrackSegment2.scaleDuration.getTimeUs() / compositionTrackSegment2.timeRange.getDuration().getTimeUs()))));
        compositionTrackSegment2.scaleDuration = TimeUtil.us2CMTime(timeUs);
        float timeUs2 = compositionTrackSegment.scaleDuration.getTimeUs() / compositionTrackSegment.timeRange.getDuration().getTimeUs();
        long timeUs3 = cMTimeRange.getStart().getTimeUs() - segmentStartTime;
        long j16 = (long) (timeUs3 * timeUs2);
        compositionTrackSegment.timeRange = new CMTimeRange(TimeUtil.us2CMTime(compositionTrackSegment.timeRange.getStart().getTimeUs() + j16), TimeUtil.us2CMTime(compositionTrackSegment.timeRange.getDuration().getTimeUs() - j16));
        compositionTrackSegment.scaleDuration = TimeUtil.us2CMTime(compositionTrackSegment.scaleDuration.getTimeUs() - timeUs3);
        for (int size = ((CompositionTrack) this).segments.size() - 1; size >= 0; size--) {
            if (size > iFindSegmentIndexAt2 || size < iFindSegmentIndexAt) {
                ((CompositionTrack) this).segments.remove(size);
            }
        }
    }

    @Override // com.tencent.tav.asset.AssetTrack
    public CMTime getDuration() {
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (int i16 = 0; i16 < ((CompositionTrack) this).segments.size(); i16++) {
            cMTimeAdd = cMTimeAdd.add(((CompositionTrack) this).segments.get(i16).getScaleDuration());
        }
        return cMTimeAdd;
    }

    public String getExtendedLanguageTag() {
        return this.extendedLanguageTag;
    }

    public String getLanguageCode() {
        return this.languageCode;
    }

    public void insertCompositionTrackSegment(CompositionTrackSegment compositionTrackSegment) {
        CGSize cGSize = this.naturalSize;
        if ((cGSize == null || cGSize.equals(CGSize.CGSizeZero)) && compositionTrackSegment.getSourceType() == 3 && !TextUtils.isEmpty(compositionTrackSegment.getSourcePath())) {
            this.naturalSize = ImageDecoder.getDefaultOutputImageSize(compositionTrackSegment.getSourcePath());
        }
        CMTimeRange target = compositionTrackSegment.timeMapping.getTarget();
        CMTime start = target.getStart();
        if (((CompositionTrack) this).segments.size() == 0) {
            if (target.getStart().value > 0) {
                ((CompositionTrack) this).segments.add(new CompositionTrackSegment(new CMTimeRange(CMTime.CMTimeZero, target.getStart())));
            }
            insertSegment(compositionTrackSegment, -1);
            return;
        }
        int iFindSegmentIndexAt = findSegmentIndexAt(start, false);
        if (iFindSegmentIndexAt != -1) {
            CMTime segmentStartCMTime = getSegmentStartCMTime(iFindSegmentIndexAt);
            if (start.equalsTo(segmentStartCMTime)) {
                insertSegment(compositionTrackSegment, iFindSegmentIndexAt);
            } else {
                CompositionTrackSegment[] compositionTrackSegmentArrSplit = split(((CompositionTrack) this).segments.remove(iFindSegmentIndexAt), start.sub(segmentStartCMTime));
                if (compositionTrackSegmentArrSplit[1].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit[1]);
                }
                insertSegment(compositionTrackSegment, iFindSegmentIndexAt);
                if (compositionTrackSegmentArrSplit[0].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit[0]);
                }
            }
        } else {
            CMTime segmentStartCMTime2 = getSegmentStartCMTime(((CompositionTrack) this).segments.size());
            if (start.bigThan(segmentStartCMTime2)) {
                ((CompositionTrack) this).segments.add(new CompositionTrackSegment(new CMTimeRange(segmentStartCMTime2, start.sub(segmentStartCMTime2))));
            }
            insertSegment(compositionTrackSegment, -1);
        }
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (CompositionTrackSegment compositionTrackSegment2 : ((CompositionTrack) this).segments) {
            compositionTrackSegment2.updateTargetTimeRange(new CMTimeRange(cMTimeAdd, compositionTrackSegment2.scaleDuration));
            cMTimeAdd = cMTimeAdd.add(compositionTrackSegment2.scaleDuration);
        }
        updateTimeRange();
    }

    public void insertEmptyTimeRange(CMTimeRange cMTimeRange) {
        insertTimeRange(cMTimeRange, null, cMTimeRange.getStart());
    }

    public boolean insertTimeRange(CMTimeRange cMTimeRange, AssetTrack assetTrack, CMTime cMTime) {
        if (this.timeRange == null) {
            CMTime cMTime2 = CMTime.CMTimeZero;
            this.timeRange = new CMTimeRange(cMTime2, cMTime2);
        }
        CGSize cGSize = this.naturalSize;
        if ((cGSize == null || cGSize.equals(CGSize.CGSizeZero)) && assetTrack != null) {
            this.naturalSize = assetTrack.naturalSize;
        }
        if (this.preferredRotation == 0 && assetTrack != null) {
            this.preferredRotation = assetTrack.preferredRotation;
        }
        if (cMTime == CMTime.CMTimeInvalid || cMTime.getValue() < 0) {
            insertTimeRange(cMTimeRange, new CMTimeRange(this.timeRange.getDuration(), cMTimeRange.getDuration()), assetTrack, -1);
            return true;
        }
        if (cMTimeRange.getDuration().value <= 0) {
            return false;
        }
        CMTimeRange cMTimeRange2 = new CMTimeRange(cMTime, cMTimeRange.getDuration());
        if (((CompositionTrack) this).segments.size() == 0) {
            if (cMTime.value > 0) {
                ((CompositionTrack) this).segments.add(new CompositionTrackSegment(new CMTimeRange(CMTime.CMTimeZero, cMTime)));
            }
            insertTimeRange(cMTimeRange, cMTimeRange2, assetTrack, -1);
            return true;
        }
        int iFindSegmentIndexAt = findSegmentIndexAt(cMTime, false);
        if (iFindSegmentIndexAt != -1) {
            CMTime segmentStartCMTime = getSegmentStartCMTime(iFindSegmentIndexAt);
            if (cMTime.equalsTo(segmentStartCMTime)) {
                insertTimeRange(cMTimeRange, cMTimeRange2, assetTrack, iFindSegmentIndexAt);
            } else {
                CompositionTrackSegment[] compositionTrackSegmentArrSplit = split(((CompositionTrack) this).segments.remove(iFindSegmentIndexAt), cMTime.sub(segmentStartCMTime));
                if (compositionTrackSegmentArrSplit[1].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit[1]);
                }
                insertTimeRange(cMTimeRange, cMTimeRange, assetTrack, iFindSegmentIndexAt);
                if (compositionTrackSegmentArrSplit[0].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit[0]);
                }
            }
        } else {
            CMTime segmentStartCMTime2 = getSegmentStartCMTime(((CompositionTrack) this).segments.size());
            if (cMTime.bigThan(segmentStartCMTime2)) {
                ((CompositionTrack) this).segments.add(new CompositionTrackSegment(new CMTimeRange(segmentStartCMTime2, cMTime.sub(segmentStartCMTime2))));
            }
            insertTimeRange(cMTimeRange, cMTimeRange2, assetTrack, -1);
        }
        updateTimeRange();
        return true;
    }

    public void removeTimeRange(CMTimeRange cMTimeRange) {
        if (cMTimeRange == null || !cMTimeRange.isLegal()) {
            return;
        }
        CMTime start = cMTimeRange.getStart();
        CMTime cMTime = CMTime.CMTimeOne;
        insertEmptyTimeRange(new CMTimeRange(start, cMTime));
        insertEmptyTimeRange(new CMTimeRange(cMTimeRange.getEnd().add(cMTime), cMTime));
        int iFindSegmentIndexAt = findSegmentIndexAt(cMTimeRange.getStart(), false);
        int iFindSegmentIndexAt2 = findSegmentIndexAt(cMTimeRange.getEnd().add(cMTime), false);
        ArrayList arrayList = new ArrayList();
        for (int i16 = 0; i16 < ((CompositionTrack) this).segments.size(); i16++) {
            if (i16 < iFindSegmentIndexAt || i16 > iFindSegmentIndexAt2) {
                arrayList.add(((CompositionTrack) this).segments.get(i16));
            }
        }
        ((CompositionTrack) this).segments = arrayList;
        updateTimeRange();
        updateSegmentsStartTimeAfterRemoved(cMTimeRange);
    }

    public void scaleTimeRange(CMTimeRange cMTimeRange, CMTime cMTime) {
        List<CompositionTrackSegment> list;
        int iFindSegmentIndexAt;
        CMTime cMTimeSub;
        CMTime start = cMTimeRange.getStart();
        CMTime end = cMTimeRange.getEnd();
        if (cMTimeRange.getDuration().getTimeUs() <= 0 || (list = ((CompositionTrack) this).segments) == null || list.size() == 0 || (iFindSegmentIndexAt = findSegmentIndexAt(cMTimeRange.getStart(), false)) == -1) {
            return;
        }
        int iFindSegmentIndexAt2 = findSegmentIndexAt(cMTimeRange.getEnd(), false);
        if (iFindSegmentIndexAt2 == -1) {
            iFindSegmentIndexAt2 = ((CompositionTrack) this).segments.size() - 1;
        } else if (getSegmentStartCMTime(iFindSegmentIndexAt2).equalsTo(cMTimeRange.getEnd())) {
            iFindSegmentIndexAt2--;
        }
        if (iFindSegmentIndexAt == iFindSegmentIndexAt2) {
            CMTime segmentStartCMTime = getSegmentStartCMTime(iFindSegmentIndexAt);
            CompositionTrackSegment compositionTrackSegmentRemove = ((CompositionTrack) this).segments.remove(iFindSegmentIndexAt);
            if (end.smallThan(segmentStartCMTime.add(compositionTrackSegmentRemove.scaleDuration))) {
                CompositionTrackSegment[] compositionTrackSegmentArrSplit = split(compositionTrackSegmentRemove, start.sub(segmentStartCMTime));
                compositionTrackSegmentRemove = compositionTrackSegmentArrSplit[0];
                if (compositionTrackSegmentArrSplit[1].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit[1]);
                }
            }
            if (start.bigThan(segmentStartCMTime)) {
                CompositionTrackSegment[] compositionTrackSegmentArrSplit2 = split(compositionTrackSegmentRemove, start.sub(segmentStartCMTime));
                compositionTrackSegmentArrSplit2[1].scaleDuration = cMTime;
                if (cMTime.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit2[1]);
                }
                if (compositionTrackSegmentArrSplit2[0].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit2[0]);
                }
            } else {
                compositionTrackSegmentRemove.scaleDuration = cMTime;
                ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentRemove);
            }
        } else {
            CMTime segmentStartCMTime2 = getSegmentStartCMTime(iFindSegmentIndexAt);
            CMTime segmentStartCMTime3 = getSegmentStartCMTime(iFindSegmentIndexAt2);
            if (start.bigThan(segmentStartCMTime2)) {
                CompositionTrackSegment[] compositionTrackSegmentArrSplit3 = split(((CompositionTrack) this).segments.remove(iFindSegmentIndexAt), start.sub(segmentStartCMTime2));
                CompositionTrackSegment compositionTrackSegment = compositionTrackSegmentArrSplit3[1];
                compositionTrackSegment.scaleDuration = cMTime.multi(compositionTrackSegment.scaleDuration).divide(cMTimeRange.getDuration());
                cMTimeSub = cMTime.sub(compositionTrackSegmentArrSplit3[1].scaleDuration);
                if (compositionTrackSegmentArrSplit3[1].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit3[1]);
                }
                if (compositionTrackSegmentArrSplit3[0].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt, compositionTrackSegmentArrSplit3[0]);
                }
            } else {
                CompositionTrackSegment compositionTrackSegment2 = ((CompositionTrack) this).segments.get(iFindSegmentIndexAt);
                CMTime cMTimeDivide = cMTime.multi(compositionTrackSegment2.scaleDuration).divide(cMTimeRange.getDuration());
                compositionTrackSegment2.scaleDuration = cMTimeDivide;
                cMTimeSub = cMTime.sub(cMTimeDivide);
            }
            for (int i16 = iFindSegmentIndexAt + 1; i16 < iFindSegmentIndexAt2; i16++) {
                CompositionTrackSegment compositionTrackSegment3 = ((CompositionTrack) this).segments.get(i16);
                CMTime cMTimeDivide2 = cMTimeSub.multi(compositionTrackSegment3.scaleDuration).divide(cMTimeRange.getDuration());
                compositionTrackSegment3.scaleDuration = cMTimeDivide2;
                cMTimeSub = cMTimeSub.sub(cMTimeDivide2);
            }
            CompositionTrackSegment compositionTrackSegment4 = ((CompositionTrack) this).segments.get(iFindSegmentIndexAt2);
            if (end.smallThan(segmentStartCMTime3.add(compositionTrackSegment4.scaleDuration))) {
                CompositionTrackSegment[] compositionTrackSegmentArrSplit4 = split(((CompositionTrack) this).segments.remove(iFindSegmentIndexAt2), end.sub(segmentStartCMTime3));
                compositionTrackSegmentArrSplit4[0].scaleDuration = cMTimeSub;
                if (compositionTrackSegmentArrSplit4[1].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt2, compositionTrackSegmentArrSplit4[1]);
                }
                if (compositionTrackSegmentArrSplit4[0].scaleDuration.getTimeUs() > 0) {
                    ((CompositionTrack) this).segments.add(iFindSegmentIndexAt2, compositionTrackSegmentArrSplit4[0]);
                }
            } else {
                compositionTrackSegment4.scaleDuration = cMTimeSub;
            }
        }
        CMTime cMTimeAdd = CMTime.CMTimeZero;
        for (CompositionTrackSegment compositionTrackSegment5 : ((CompositionTrack) this).segments) {
            compositionTrackSegment5.updateTargetTimeRange(new CMTimeRange(cMTimeAdd, compositionTrackSegment5.scaleDuration));
            cMTimeAdd = cMTimeAdd.add(compositionTrackSegment5.scaleDuration);
        }
        updateTimeRange();
    }

    public void setExtendedLanguageTag(String str) {
        this.extendedLanguageTag = str;
    }

    public void setLanguageCode(String str) {
        this.languageCode = str;
    }

    public void setNaturalSize(CGSize cGSize) {
        this.naturalSize = cGSize;
    }

    public void setNaturalTimeScale(int i16) {
        this.naturalTimeScale = i16;
    }

    @Override // com.tencent.tav.asset.AssetTrack
    public void setPreferredTransform(Matrix matrix) {
        this.preferredTransform = matrix;
    }

    @Override // com.tencent.tav.asset.AssetTrack
    public void setPreferredVolume(float f16) {
        this.preferredVolume = f16;
    }

    public void setSegments(List<CompositionTrackSegment> list) {
        ((CompositionTrack) this).segments = list;
    }

    public boolean validateTrackSegments(List<CompositionTrackSegment> list) {
        return false;
    }

    private void insertTimeRange(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2, AssetTrack assetTrack, int i16) {
        CompositionTrackSegment compositionTrackSegment;
        if (assetTrack instanceof CompositionTrack) {
            insertTimeRange(cMTimeRange, cMTimeRange2, (CompositionTrack) assetTrack, i16);
            return;
        }
        if (assetTrack != null) {
            compositionTrackSegment = new CompositionTrackSegment(assetTrack.getSourcePath(), assetTrack.getTrackID(), cMTimeRange, cMTimeRange2, assetTrack.getMediaType());
        } else {
            compositionTrackSegment = new CompositionTrackSegment(cMTimeRange2);
        }
        if (i16 >= 0) {
            ((CompositionTrack) this).segments.add(i16, compositionTrackSegment);
        } else {
            ((CompositionTrack) this).segments.add(compositionTrackSegment);
        }
        updateTimeRange();
    }

    private void insertTimeRange(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2, CompositionTrack compositionTrack, int i16) {
        CMTime cMTime;
        CMTime start = cMTimeRange.getStart();
        CMTime end = cMTimeRange.getEnd();
        CMTime start2 = cMTimeRange2.getStart();
        float durationUs = (cMTimeRange2.getDurationUs() * 1.0f) / cMTimeRange.getDurationUs();
        CMTime cMTimeAdd = start2;
        int i17 = i16;
        for (CompositionTrackSegment compositionTrackSegment : compositionTrack.getSegments()) {
            CMTimeRange target = compositionTrackSegment.getTimeMapping().getTarget();
            CMTime start3 = target.getStart();
            CMTime end2 = target.getEnd();
            CMTime cMTimeM291clone = start3.m291clone();
            CMTime cMTimeM291clone2 = end2.m291clone();
            if (start3.smallThan(start)) {
                cMTimeM291clone = cMTimeRange.getStart();
            } else if (start3.bigThan(end)) {
                cMTimeM291clone = CMTime.CMTimeInvalid;
            }
            if (end2.smallThan(start)) {
                cMTimeM291clone2 = CMTime.CMTimeInvalid;
            } else if (end2.bigThan(end)) {
                cMTimeM291clone2 = end;
            }
            if (!cMTimeM291clone.equalsTo(cMTimeM291clone2) && cMTimeM291clone != (cMTime = CMTime.CMTimeInvalid) && cMTimeM291clone2 != cMTime) {
                CMTime cMTimeSub = cMTimeM291clone.sub(start3);
                CMTime cMTimeSub2 = cMTimeM291clone2.sub(cMTimeM291clone);
                CMTime cMTimeMulti = cMTimeSub2.multi(durationUs);
                CMTimeRange cMTimeRange3 = new CMTimeRange(compositionTrackSegment.timeMapping.getSource().getStart().add(cMTimeSub.divide((compositionTrackSegment.timeMapping.getTarget().getDurationUs() * 1.0f) / compositionTrackSegment.timeMapping.getSource().getDurationUs())), cMTimeSub2);
                CMTimeRange cMTimeRange4 = new CMTimeRange(cMTimeAdd, cMTimeMulti);
                cMTimeAdd = cMTimeAdd.add(cMTimeMulti);
                CompositionTrackSegment compositionTrackSegment2 = new CompositionTrackSegment(compositionTrackSegment.getSourcePath(), this.trackID, cMTimeRange3, cMTimeRange4, compositionTrackSegment.getSourceType());
                if (i17 >= 0) {
                    ((CompositionTrack) this).segments.add(i17, compositionTrackSegment2);
                    i17++;
                } else {
                    ((CompositionTrack) this).segments.add(compositionTrackSegment2);
                }
            }
        }
        updateTimeRange();
    }
}
