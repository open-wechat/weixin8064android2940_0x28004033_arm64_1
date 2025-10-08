package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j1 {

    /* renamed from: a, reason: collision with root package name */
    public final int f156296a;

    /* renamed from: b, reason: collision with root package name */
    public final float f156297b;

    /* renamed from: c, reason: collision with root package name */
    public final float f156298c;

    /* renamed from: d, reason: collision with root package name */
    public final float f156299d;

    /* renamed from: e, reason: collision with root package name */
    public final n1 f156300e;

    public j1(int i16, float f16, float f17, float f18, n1 n1Var) {
        this.f156296a = i16;
        this.f156297b = f16;
        this.f156298c = f17;
        this.f156299d = f18;
        this.f156300e = n1Var;
    }

    public final float a() {
        SnsMethodCalculate.markStartTimeMs("getLoopStartTime", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
        SnsMethodCalculate.markEndTimeMs("getLoopStartTime", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
        return this.f156298c;
    }

    public final n1 b() {
        SnsMethodCalculate.markStartTimeMs("getPlayStateInfo", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
        SnsMethodCalculate.markEndTimeMs("getPlayStateInfo", "com.tencent.mm.plugin.sns.storage.PlayModeInfo");
        return this.f156300e;
    }
}
