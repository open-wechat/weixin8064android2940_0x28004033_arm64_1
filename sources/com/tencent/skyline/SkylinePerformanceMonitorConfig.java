package com.tencent.skyline;

import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003J'\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007H\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014\u00a8\u0006 "}, d2 = {"Lcom/tencent/skyline/SkylinePerformanceMonitorConfig;", "", "slowFrameStackConfig", "Lcom/tencent/skyline/SlowFrameStackConfig;", "slowDisplayFrameConfig", "Lcom/tencent/skyline/SlowDisplayFrameConfig;", "pageMonitorConfig", "Lcom/tencent/skyline/PageMonitorConfig;", "(Lcom/tencent/skyline/SlowFrameStackConfig;Lcom/tencent/skyline/SlowDisplayFrameConfig;Lcom/tencent/skyline/PageMonitorConfig;)V", "getPageMonitorConfig", "()Lcom/tencent/skyline/PageMonitorConfig;", "setPageMonitorConfig", "(Lcom/tencent/skyline/PageMonitorConfig;)V", "getSlowDisplayFrameConfig", "()Lcom/tencent/skyline/SlowDisplayFrameConfig;", "setSlowDisplayFrameConfig", "(Lcom/tencent/skyline/SlowDisplayFrameConfig;)V", "getSlowFrameStackConfig", "()Lcom/tencent/skyline/SlowFrameStackConfig;", "setSlowFrameStackConfig", "(Lcom/tencent/skyline/SlowFrameStackConfig;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "", "skyline_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class SkylinePerformanceMonitorConfig {
    private PageMonitorConfig pageMonitorConfig;
    private SlowDisplayFrameConfig slowDisplayFrameConfig;
    private SlowFrameStackConfig slowFrameStackConfig;

    public SkylinePerformanceMonitorConfig(SlowFrameStackConfig slowFrameStackConfig, SlowDisplayFrameConfig slowDisplayFrameConfig, PageMonitorConfig pageMonitorConfig) {
        o.g(slowFrameStackConfig, "slowFrameStackConfig");
        o.g(slowDisplayFrameConfig, "slowDisplayFrameConfig");
        o.g(pageMonitorConfig, "pageMonitorConfig");
        this.slowFrameStackConfig = slowFrameStackConfig;
        this.slowDisplayFrameConfig = slowDisplayFrameConfig;
        this.pageMonitorConfig = pageMonitorConfig;
    }

    public static /* synthetic */ SkylinePerformanceMonitorConfig copy$default(SkylinePerformanceMonitorConfig skylinePerformanceMonitorConfig, SlowFrameStackConfig slowFrameStackConfig, SlowDisplayFrameConfig slowDisplayFrameConfig, PageMonitorConfig pageMonitorConfig, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            slowFrameStackConfig = skylinePerformanceMonitorConfig.slowFrameStackConfig;
        }
        if ((i16 & 2) != 0) {
            slowDisplayFrameConfig = skylinePerformanceMonitorConfig.slowDisplayFrameConfig;
        }
        if ((i16 & 4) != 0) {
            pageMonitorConfig = skylinePerformanceMonitorConfig.pageMonitorConfig;
        }
        return skylinePerformanceMonitorConfig.copy(slowFrameStackConfig, slowDisplayFrameConfig, pageMonitorConfig);
    }

    /* renamed from: component1, reason: from getter */
    public final SlowFrameStackConfig getSlowFrameStackConfig() {
        return this.slowFrameStackConfig;
    }

    /* renamed from: component2, reason: from getter */
    public final SlowDisplayFrameConfig getSlowDisplayFrameConfig() {
        return this.slowDisplayFrameConfig;
    }

    /* renamed from: component3, reason: from getter */
    public final PageMonitorConfig getPageMonitorConfig() {
        return this.pageMonitorConfig;
    }

    public final SkylinePerformanceMonitorConfig copy(SlowFrameStackConfig slowFrameStackConfig, SlowDisplayFrameConfig slowDisplayFrameConfig, PageMonitorConfig pageMonitorConfig) {
        o.g(slowFrameStackConfig, "slowFrameStackConfig");
        o.g(slowDisplayFrameConfig, "slowDisplayFrameConfig");
        o.g(pageMonitorConfig, "pageMonitorConfig");
        return new SkylinePerformanceMonitorConfig(slowFrameStackConfig, slowDisplayFrameConfig, pageMonitorConfig);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SkylinePerformanceMonitorConfig)) {
            return false;
        }
        SkylinePerformanceMonitorConfig skylinePerformanceMonitorConfig = (SkylinePerformanceMonitorConfig) other;
        return o.b(this.slowFrameStackConfig, skylinePerformanceMonitorConfig.slowFrameStackConfig) && o.b(this.slowDisplayFrameConfig, skylinePerformanceMonitorConfig.slowDisplayFrameConfig) && o.b(this.pageMonitorConfig, skylinePerformanceMonitorConfig.pageMonitorConfig);
    }

    public final PageMonitorConfig getPageMonitorConfig() {
        return this.pageMonitorConfig;
    }

    public final SlowDisplayFrameConfig getSlowDisplayFrameConfig() {
        return this.slowDisplayFrameConfig;
    }

    public final SlowFrameStackConfig getSlowFrameStackConfig() {
        return this.slowFrameStackConfig;
    }

    public int hashCode() {
        return (((this.slowFrameStackConfig.hashCode() * 31) + this.slowDisplayFrameConfig.hashCode()) * 31) + this.pageMonitorConfig.hashCode();
    }

    public final void setPageMonitorConfig(PageMonitorConfig pageMonitorConfig) {
        o.g(pageMonitorConfig, "<set-?>");
        this.pageMonitorConfig = pageMonitorConfig;
    }

    public final void setSlowDisplayFrameConfig(SlowDisplayFrameConfig slowDisplayFrameConfig) {
        o.g(slowDisplayFrameConfig, "<set-?>");
        this.slowDisplayFrameConfig = slowDisplayFrameConfig;
    }

    public final void setSlowFrameStackConfig(SlowFrameStackConfig slowFrameStackConfig) {
        o.g(slowFrameStackConfig, "<set-?>");
        this.slowFrameStackConfig = slowFrameStackConfig;
    }

    public String toString() {
        return "SkylinePerformanceMonitorConfig(slowFrameStackConfig=" + this.slowFrameStackConfig + ", slowDisplayFrameConfig=" + this.slowDisplayFrameConfig + ", pageMonitorConfig=" + this.pageMonitorConfig + ')';
    }
}
