package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public final class w0 {

    /* renamed from: a, reason: collision with root package name */
    public final q84 f156419a;

    /* renamed from: b, reason: collision with root package name */
    public final q84 f156420b;

    /* renamed from: c, reason: collision with root package name */
    public final q84 f156421c;

    /* renamed from: d, reason: collision with root package name */
    public final j1 f156422d;

    /* renamed from: e, reason: collision with root package name */
    public final int f156423e;

    public w0(q84 q84Var, q84 q84Var2, q84 q84Var3, j1 playModeInfo, int i16) {
        kotlin.jvm.internal.o.g(playModeInfo, "playModeInfo");
        this.f156419a = q84Var;
        this.f156420b = q84Var2;
        this.f156421c = q84Var3;
        this.f156422d = playModeInfo;
        this.f156423e = i16;
    }

    public final q84 a() {
        SnsMethodCalculate.markStartTimeMs("getOneToOneHighMedia", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo");
        SnsMethodCalculate.markEndTimeMs("getOneToOneHighMedia", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo");
        return this.f156420b;
    }

    public final j1 b() {
        SnsMethodCalculate.markStartTimeMs("getPlayModeInfo", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo");
        SnsMethodCalculate.markEndTimeMs("getPlayModeInfo", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo");
        return this.f156422d;
    }

    public final int c() {
        SnsMethodCalculate.markStartTimeMs("getVideoCompositeType", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo");
        SnsMethodCalculate.markEndTimeMs("getVideoCompositeType", "com.tencent.mm.plugin.sns.storage.AlphaVideoInfo");
        return this.f156423e;
    }
}
