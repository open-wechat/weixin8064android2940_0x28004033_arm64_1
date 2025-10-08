package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    public final int f156445a;

    /* renamed from: b, reason: collision with root package name */
    public final int f156446b;

    /* renamed from: c, reason: collision with root package name */
    public final int f156447c;

    @mx3.k1(resType = 5)
    private final AdClickActionInfo clickActionInfo;

    /* renamed from: d, reason: collision with root package name */
    public final int f156448d;

    /* renamed from: e, reason: collision with root package name */
    public final float f156449e;

    /* renamed from: f, reason: collision with root package name */
    public final float f156450f;

    public z(int i16, int i17, int i18, int i19, float f16, float f17, AdClickActionInfo clickActionInfo) {
        kotlin.jvm.internal.o.g(clickActionInfo, "clickActionInfo");
        this.f156445a = i16;
        this.f156446b = i17;
        this.f156447c = i18;
        this.f156448d = i19;
        this.f156449e = f16;
        this.f156450f = f17;
        this.clickActionInfo = clickActionInfo;
    }

    public final AdClickActionInfo a() {
        SnsMethodCalculate.markStartTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
        AdClickActionInfo adClickActionInfo = this.clickActionInfo;
        SnsMethodCalculate.markEndTimeMs("getClickActionInfo", "com.tencent.mm.plugin.sns.storage.AdBreakFrameClickInfo");
        return adClickActionInfo;
    }
}
