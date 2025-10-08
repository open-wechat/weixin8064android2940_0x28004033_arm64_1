package com.tencent.tav.coremedia;

/* loaded from: classes13.dex */
public class CMTimeRange implements Cloneable {
    public static CMTimeRange CMTimeRangeInvalid;
    private CMTime duration;
    private CMTime end;
    private CMTime start;

    static {
        CMTime cMTime = CMTime.CMTimeZero;
        CMTimeRangeInvalid = new CMTimeRange(cMTime, cMTime);
    }

    public CMTimeRange(CMTime cMTime, CMTime cMTime2) {
        this.start = cMTime;
        this.duration = cMTime2;
        this.end = cMTime.add(cMTime2);
    }

    public static CMTimeRange fromMs(long j16, long j17) {
        return new CMTimeRange(CMTime.fromMs(j16), CMTime.fromMs(j17));
    }

    public static CMTimeRange fromSeconds(float f16, float f17) {
        return new CMTimeRange(CMTime.fromSeconds(f16), CMTime.fromSeconds(f17));
    }

    public static CMTimeRange fromUs(long j16, long j17) {
        return new CMTimeRange(CMTime.fromUs(j16), CMTime.fromUs(j17));
    }

    public static CMTimeRange getIntersection(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
        if (cMTimeRange == null || cMTimeRange2 == null) {
            return CMTimeRangeInvalid;
        }
        CMTimeRange cMTimeRangeM292clone = cMTimeRange.m292clone();
        CMTimeRange cMTimeRangeM292clone2 = cMTimeRange2.m292clone();
        if (cMTimeRangeM292clone.getStartUs() > cMTimeRangeM292clone2.getStartUs()) {
            cMTimeRangeM292clone2 = cMTimeRangeM292clone;
            cMTimeRangeM292clone = cMTimeRangeM292clone2;
        }
        return (cMTimeRangeM292clone.getEndUs() <= cMTimeRangeM292clone2.getStartUs() || cMTimeRangeM292clone.getEndUs() >= cMTimeRangeM292clone2.getEndUs()) ? cMTimeRangeM292clone.getEndUs() >= cMTimeRangeM292clone2.getEndUs() ? cMTimeRangeM292clone2 : cMTimeRangeM292clone.getEndUs() < cMTimeRangeM292clone2.getStartUs() ? CMTimeRangeInvalid : CMTimeRangeInvalid : new CMTimeRange(cMTimeRangeM292clone2.getStart(), cMTimeRangeM292clone.getEnd().sub(cMTimeRangeM292clone2.getStart()));
    }

    public static CMTimeRange[] getUnions(CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
        CMTimeRange[] cMTimeRangeArr = new CMTimeRange[2];
        if (cMTimeRange == null) {
            cMTimeRangeArr[0] = cMTimeRange2;
        } else if (cMTimeRange2 == null) {
            cMTimeRangeArr[0] = cMTimeRange;
        } else {
            CMTimeRange cMTimeRangeM292clone = cMTimeRange.m292clone();
            CMTimeRange cMTimeRangeM292clone2 = cMTimeRange2.m292clone();
            if (cMTimeRangeM292clone.getStartUs() > cMTimeRangeM292clone2.getStartUs()) {
                cMTimeRangeM292clone2 = cMTimeRangeM292clone;
                cMTimeRangeM292clone = cMTimeRangeM292clone2;
            }
            cMTimeRangeArr[0] = cMTimeRangeM292clone;
            if (cMTimeRangeM292clone.getEndUs() >= cMTimeRangeM292clone2.getStartUs() && cMTimeRangeM292clone.getEndUs() < cMTimeRangeM292clone2.getEndUs()) {
                cMTimeRangeArr[1] = new CMTimeRange(cMTimeRangeM292clone.getEnd(), cMTimeRangeM292clone2.getEnd().sub(cMTimeRangeM292clone.getEnd()));
            } else if (cMTimeRangeM292clone.getEndUs() >= cMTimeRangeM292clone2.getEndUs()) {
                cMTimeRangeArr[1] = null;
            } else if (cMTimeRangeM292clone.getEndUs() < cMTimeRangeM292clone2.getStartUs()) {
                cMTimeRangeArr[1] = cMTimeRangeM292clone2;
            }
        }
        return cMTimeRangeArr;
    }

    public boolean containsTime(CMTime cMTime) {
        return getStartUs() <= cMTime.getTimeUs() && getEndUs() > cMTime.getTimeUs();
    }

    public boolean containsTimeRange(CMTimeRange cMTimeRange) {
        return getStartUs() <= cMTimeRange.getStartUs() && getEndUs() >= cMTimeRange.getEndUs();
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof CMTimeRange)) {
            return false;
        }
        CMTimeRange cMTimeRange = (CMTimeRange) obj;
        return this.start.equals(cMTimeRange.start) && this.duration.equals(cMTimeRange.duration);
    }

    public CMTime getDuration() {
        return this.duration;
    }

    public long getDurationUs() {
        return this.duration.getTimeUs();
    }

    public CMTime getEnd() {
        return this.end;
    }

    public long getEndUs() {
        return getStartUs() + getDurationUs();
    }

    public CMTime getStart() {
        return this.start;
    }

    public long getStartUs() {
        return this.start.getTimeUs();
    }

    public boolean isLegal() {
        return getStartUs() >= 0 && getDurationUs() > 0;
    }

    public void setDuration(CMTime cMTime) {
        this.duration = cMTime;
        this.end = this.start.add(cMTime);
    }

    public void setStart(CMTime cMTime) {
        this.start = cMTime;
        this.end = cMTime.add(this.duration);
    }

    public CMTimeRange[] split(float f16) {
        if (f16 < 0.0f || f16 > 1.0f) {
            return null;
        }
        CMTimeRange cMTimeRange = new CMTimeRange(this.start, getDuration().multi(f16));
        return new CMTimeRange[]{cMTimeRange, new CMTimeRange(cMTimeRange.getEnd(), getDuration().multi(1.0f - f16))};
    }

    public String toSimpleString() {
        return "CMTimeRange{startUs=" + this.start.getTimeUs() + ", durationUs=" + this.duration.getTimeUs() + '}';
    }

    public String toString() {
        return "CMTimeRange{start=" + this.start + ", duration=" + this.duration + ", end=" + this.end + '}';
    }

    /* renamed from: clone, reason: merged with bridge method [inline-methods] */
    public CMTimeRange m292clone() {
        return new CMTimeRange(this.start, this.duration);
    }
}
