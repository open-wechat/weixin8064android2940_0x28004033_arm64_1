package com.tencent.tavkit.component;

import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;

/* loaded from: classes13.dex */
public class TAVTimeEffect {
    private CMTimeRange timeRange;
    private CMTime scaledDuration = CMTime.CMTimeInvalid;
    private int loopCount = 1;
    private boolean reverse = false;
    private boolean freeze = false;

    public int getLoopCount() {
        return Math.abs(this.loopCount);
    }

    public CMTime getScaledDuration() {
        return this.scaledDuration;
    }

    public CMTimeRange getTimeRange() {
        return this.timeRange;
    }

    public boolean isFreeze() {
        return this.freeze;
    }

    public boolean isReverse() {
        return this.reverse;
    }

    public void setFreeze(boolean z16) {
        this.freeze = z16;
    }

    public void setLoopCount(int i16) {
        this.loopCount = i16;
    }

    public void setReverse(boolean z16) {
        this.reverse = z16;
    }

    public void setScaledDuration(CMTime cMTime) {
        this.scaledDuration = cMTime;
    }

    public void setTimeRange(CMTimeRange cMTimeRange) {
        this.timeRange = cMTimeRange;
    }
}
