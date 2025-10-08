package com.tencent.skyline;

import kotlin.Metadata;
import kotlin.jvm.internal.i;

@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00032\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\r\"\u0004\b\u0011\u0010\u000f\u00a8\u0006\u001b"}, d2 = {"Lcom/tencent/skyline/SlowFrameStackConfig;", "", "enableAnrDetect", "", "uiThreshold", "", "rasterThreshold", "(ZII)V", "getEnableAnrDetect", "()Z", "setEnableAnrDetect", "(Z)V", "getRasterThreshold", "()I", "setRasterThreshold", "(I)V", "getUiThreshold", "setUiThreshold", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "toString", "", "skyline_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SlowFrameStackConfig {
    private boolean enableAnrDetect;
    private int rasterThreshold;
    private int uiThreshold;

    public SlowFrameStackConfig() {
        this(false, 0, 0, 7, null);
    }

    public static /* synthetic */ SlowFrameStackConfig copy$default(SlowFrameStackConfig slowFrameStackConfig, boolean z16, int i16, int i17, int i18, Object obj) {
        if ((i18 & 1) != 0) {
            z16 = slowFrameStackConfig.enableAnrDetect;
        }
        if ((i18 & 2) != 0) {
            i16 = slowFrameStackConfig.uiThreshold;
        }
        if ((i18 & 4) != 0) {
            i17 = slowFrameStackConfig.rasterThreshold;
        }
        return slowFrameStackConfig.copy(z16, i16, i17);
    }

    /* renamed from: component1, reason: from getter */
    public final boolean getEnableAnrDetect() {
        return this.enableAnrDetect;
    }

    /* renamed from: component2, reason: from getter */
    public final int getUiThreshold() {
        return this.uiThreshold;
    }

    /* renamed from: component3, reason: from getter */
    public final int getRasterThreshold() {
        return this.rasterThreshold;
    }

    public final SlowFrameStackConfig copy(boolean enableAnrDetect, int uiThreshold, int rasterThreshold) {
        return new SlowFrameStackConfig(enableAnrDetect, uiThreshold, rasterThreshold);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SlowFrameStackConfig)) {
            return false;
        }
        SlowFrameStackConfig slowFrameStackConfig = (SlowFrameStackConfig) other;
        return this.enableAnrDetect == slowFrameStackConfig.enableAnrDetect && this.uiThreshold == slowFrameStackConfig.uiThreshold && this.rasterThreshold == slowFrameStackConfig.rasterThreshold;
    }

    public final boolean getEnableAnrDetect() {
        return this.enableAnrDetect;
    }

    public final int getRasterThreshold() {
        return this.rasterThreshold;
    }

    public final int getUiThreshold() {
        return this.uiThreshold;
    }

    public int hashCode() {
        return (((Boolean.hashCode(this.enableAnrDetect) * 31) + Integer.hashCode(this.uiThreshold)) * 31) + Integer.hashCode(this.rasterThreshold);
    }

    public final void setEnableAnrDetect(boolean z16) {
        this.enableAnrDetect = z16;
    }

    public final void setRasterThreshold(int i16) {
        this.rasterThreshold = i16;
    }

    public final void setUiThreshold(int i16) {
        this.uiThreshold = i16;
    }

    public String toString() {
        return "SlowFrameStackConfig(enableAnrDetect=" + this.enableAnrDetect + ", uiThreshold=" + this.uiThreshold + ", rasterThreshold=" + this.rasterThreshold + ')';
    }

    public SlowFrameStackConfig(boolean z16, int i16, int i17) {
        this.enableAnrDetect = z16;
        this.uiThreshold = i16;
        this.rasterThreshold = i17;
    }

    public /* synthetic */ SlowFrameStackConfig(boolean z16, int i16, int i17, int i18, i iVar) {
        this((i18 & 1) != 0 ? false : z16, (i18 & 2) != 0 ? 0 : i16, (i18 & 4) != 0 ? 0 : i17);
    }
}
