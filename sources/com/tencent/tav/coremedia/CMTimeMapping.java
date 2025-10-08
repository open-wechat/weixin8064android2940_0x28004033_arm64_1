package com.tencent.tav.coremedia;

/* loaded from: classes13.dex */
public class CMTimeMapping {
    private CMTimeRange source;
    private CMTimeRange target;

    public CMTimeMapping(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
        this.source = cMTimeRange.m292clone();
        this.target = cMTimeRange2.m292clone();
    }

    public CMTimeRange getSource() {
        return this.source;
    }

    public CMTimeRange getTarget() {
        return this.target;
    }

    public void setSource(CMTimeRange cMTimeRange) {
        this.source = cMTimeRange.m292clone();
    }

    public void setTarget(CMTimeRange cMTimeRange) {
        this.target = cMTimeRange.m292clone();
    }

    public String toString() {
        return "CMTimeMapping{source=" + this.source.toSimpleString() + ", target=" + this.target.toSimpleString() + '}';
    }
}
