package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154359d;

    /* renamed from: e */
    public final /* synthetic */ long f154360e;

    /* renamed from: f */
    public final /* synthetic */ long f154361f;

    /* renamed from: g */
    public final /* synthetic */ f4 f154362g;

    public d4(f4 f4Var, String str, long j16, long j17) {
        this.f154362g = f4Var;
        this.f154359d = str;
        this.f154360e = j16;
        this.f154361f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$3");
        g4.e(this.f154362g.f154404d).f(this.f154359d, this.f154360e, this.f154361f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$3");
    }
}
