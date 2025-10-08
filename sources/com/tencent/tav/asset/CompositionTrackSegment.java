package com.tencent.tav.asset;

import com.tencent.tav.coremedia.CMTimeRange;
import java.net.URL;

/* loaded from: classes13.dex */
public class CompositionTrackSegment extends AssetTrackSegment {
    private String sourcePath;
    private int sourceTrackID;
    private int sourceType;
    private URL url;

    public CompositionTrackSegment(String str, int i16, CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2, int i17) {
        super(cMTimeRange, cMTimeRange2);
        this.sourcePath = str;
        this.sourceType = i17;
        this.sourceTrackID = i16;
        this.empty = false;
    }

    public String getSourcePath() {
        return this.sourcePath;
    }

    public int getSourceTrackID() {
        return this.sourceTrackID;
    }

    public int getSourceType() {
        return this.sourceType;
    }

    public URL getUrl() {
        return this.url;
    }

    public String toString() {
        return "CompositionTrackSegment{sourcePath='" + this.sourcePath + "', sourceTrackID=" + this.sourceTrackID + ", timeMapping=" + this.timeMapping + '}';
    }

    public void updateTargetTimeRange(CMTimeRange cMTimeRange) {
        this.scaleDuration = cMTimeRange.getDuration().m291clone();
        this.timeRange = cMTimeRange.m292clone();
        this.timeMapping.setTarget(cMTimeRange);
    }

    public CompositionTrackSegment(CMTimeRange cMTimeRange) {
        super(cMTimeRange, cMTimeRange);
        this.empty = true;
    }
}
