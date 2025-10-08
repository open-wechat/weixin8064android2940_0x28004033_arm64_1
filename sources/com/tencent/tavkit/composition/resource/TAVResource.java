package com.tencent.tavkit.composition.resource;

import com.tencent.tav.asset.AssetTrack;
import com.tencent.tav.asset.MutableComposition;
import com.tencent.tav.asset.MutableCompositionTrack;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tavkit.ciimage.CIImage;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public abstract class TAVResource implements Cloneable {
    protected CMTime duration;
    protected CMTime scaledDuration;
    protected CMTimeRange sourceTimeRange;

    public TAVResource() {
        CMTime cMTime = CMTime.CMTimeZero;
        this.duration = cMTime;
        this.sourceTimeRange = new CMTimeRange(cMTime, cMTime);
        this.scaledDuration = CMTime.CMTimeInvalid;
    }

    @Override // 
    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public abstract TAVResource mo301clone();

    public CMTime getDuration() {
        return this.duration;
    }

    public CMTime getScaledDuration() {
        return this.scaledDuration.equals(CMTime.CMTimeInvalid) ? this.sourceTimeRange.getDuration() : this.scaledDuration;
    }

    public CMTimeRange getSourceTimeRange() {
        return this.sourceTimeRange;
    }

    public CIImage imageAtTime(CMTime cMTime, CGSize cGSize) {
        return null;
    }

    public TrackInfo newEmptyTrackInfo(int i16, int i17) {
        AssetTrack assetTrack = tracksForType(i16).get(i17);
        TrackInfo trackInfo = new TrackInfo();
        trackInfo.setTrack(assetTrack);
        trackInfo.setSelectedTimeRange(new CMTimeRange(CMTime.CMTimeZero, new CMTime(1L, 30)));
        trackInfo.setScaleToDuration(getScaledDuration());
        return trackInfo;
    }

    public void setDuration(CMTime cMTime) {
        this.duration = cMTime;
    }

    public void setScaledDuration(CMTime cMTime) {
        this.scaledDuration = cMTime;
    }

    public void setSourceTimeRange(CMTimeRange cMTimeRange) {
        this.sourceTimeRange = cMTimeRange.m292clone();
    }

    public String toString() {
        return "TAVResource{durationUs=" + this.duration.getTimeUs() + ", sourceTimeRange=" + this.sourceTimeRange.toSimpleString() + ", scaledDurationUs=" + this.scaledDuration.getTimeUs() + '}';
    }

    public TrackInfo trackInfoForType(int i16, int i17) {
        return newEmptyTrackInfo(i16, i17);
    }

    public List<AssetTrack> tracksForType(int i16) {
        ArrayList arrayList = new ArrayList();
        MutableCompositionTrack mutableCompositionTrackAddMutableTrackWithMediaType = new MutableComposition().addMutableTrackWithMediaType(i16, 0);
        mutableCompositionTrackAddMutableTrackWithMediaType.insertEmptyTimeRange(new CMTimeRange(CMTime.CMTimeZero, this.duration));
        arrayList.add(mutableCompositionTrackAddMutableTrackWithMediaType);
        return arrayList;
    }
}
