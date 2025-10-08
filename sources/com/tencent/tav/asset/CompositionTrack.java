package com.tencent.tav.asset;

import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public class CompositionTrack extends AssetTrack<CompositionTrackSegment> {
    protected List<CompositionTrackSegment> segments;

    public CompositionTrack() {
        this.segments = new ArrayList();
    }

    @Override // com.tencent.tav.asset.AssetTrack
    public List<CompositionTrackSegment> getSegments() {
        return this.segments;
    }

    public String toString() {
        return "CompositionTrack{segments=" + this.segments + ", trackID=" + this.trackID + ", mediaType=" + this.mediaType + '}';
    }

    @Override // com.tencent.tav.asset.AssetTrack
    public CompositionTrackSegment segmentForTrackTime(CMTime cMTime) {
        CMTimeRange target;
        List<CompositionTrackSegment> list = this.segments;
        if (list == null) {
            return null;
        }
        for (CompositionTrackSegment compositionTrackSegment : list) {
            if (compositionTrackSegment != null && (target = compositionTrackSegment.getTimeMapping().getTarget()) != null && target.containsTime(cMTime) && (compositionTrackSegment instanceof CompositionTrackSegment)) {
                return compositionTrackSegment;
            }
        }
        return null;
    }

    public CompositionTrack(Asset asset, int i16, int i17, CMTimeRange cMTimeRange) {
        super(asset, i16, i17, cMTimeRange);
        this.segments = new ArrayList();
    }
}
