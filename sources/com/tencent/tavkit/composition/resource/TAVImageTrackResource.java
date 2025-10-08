package com.tencent.tavkit.composition.resource;

import com.tencent.tav.asset.CompositionTrackSegment;
import com.tencent.tav.coremedia.CGSize;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tavkit.ciimage.CIImage;

/* loaded from: classes13.dex */
public class TAVImageTrackResource extends TAVResource {
    private boolean emptyAudioTrack;
    private String path;

    public TAVImageTrackResource(String str, CMTime cMTime) {
        this(str, cMTime, true);
    }

    public String getPath() {
        return this.path;
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    public CIImage imageAtTime(CMTime cMTime, CGSize cGSize) {
        return null;
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    public TrackInfo trackInfoForType(int i16, int i17) {
        if (i16 != 1 && !this.emptyAudioTrack) {
            return null;
        }
        if (i16 == 1) {
            i16 = 3;
        }
        String str = this.path;
        CMTimeRange cMTimeRange = this.sourceTimeRange;
        CompositionTrackSegment compositionTrackSegment = new CompositionTrackSegment(str, 0, cMTimeRange, cMTimeRange, i16);
        TrackInfo trackInfo = new TrackInfo();
        trackInfo.setCompositionTrackSegment(compositionTrackSegment);
        trackInfo.setSelectedTimeRange(getSourceTimeRange());
        trackInfo.setScaleToDuration(getScaledDuration());
        return trackInfo;
    }

    public TAVImageTrackResource(String str, CMTime cMTime, boolean z16) {
        this.path = str;
        this.emptyAudioTrack = z16;
        this.duration = cMTime;
        this.sourceTimeRange = new CMTimeRange(CMTime.CMTimeZero, cMTime);
    }

    @Override // com.tencent.tavkit.composition.resource.TAVResource
    /* renamed from: clone */
    public TAVImageTrackResource mo301clone() {
        TAVImageTrackResource tAVImageTrackResource = new TAVImageTrackResource(this.path, this.duration.m291clone());
        tAVImageTrackResource.sourceTimeRange = this.sourceTimeRange.m292clone();
        tAVImageTrackResource.scaledDuration = this.scaledDuration.m291clone();
        return tAVImageTrackResource;
    }
}
