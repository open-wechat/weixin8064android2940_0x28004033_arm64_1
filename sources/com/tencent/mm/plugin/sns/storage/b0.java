package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class b0 {

    /* renamed from: b */
    public static final a0 f156221b = new a0(null);

    /* renamed from: a */
    public final w0 f156222a;

    @mx3.k1
    private final z clickInfo;

    public b0(String mediaType, w0 alphaVideoInfo, z clickInfo) {
        kotlin.jvm.internal.o.g(mediaType, "mediaType");
        kotlin.jvm.internal.o.g(alphaVideoInfo, "alphaVideoInfo");
        kotlin.jvm.internal.o.g(clickInfo, "clickInfo");
        this.f156222a = alphaVideoInfo;
        this.clickInfo = clickInfo;
    }

    public final w0 a() {
        SnsMethodCalculate.markStartTimeMs("getAlphaVideoInfo", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo");
        SnsMethodCalculate.markEndTimeMs("getAlphaVideoInfo", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo");
        return this.f156222a;
    }

    public final z b() {
        SnsMethodCalculate.markStartTimeMs("getClickInfo", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo");
        z zVar = this.clickInfo;
        SnsMethodCalculate.markEndTimeMs("getClickInfo", "com.tencent.mm.plugin.sns.storage.AdBreakFrameInfo");
        return zVar;
    }
}
