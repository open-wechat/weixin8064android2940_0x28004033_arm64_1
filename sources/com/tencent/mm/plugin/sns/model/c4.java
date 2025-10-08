package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c4 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154333d;

    /* renamed from: e */
    public final /* synthetic */ long f154334e;

    /* renamed from: f */
    public final /* synthetic */ long f154335f;

    /* renamed from: g */
    public final /* synthetic */ f4 f154336g;

    public c4(f4 f4Var, String str, long j16, long j17) {
        this.f154336g = f4Var;
        this.f154333d = str;
        this.f154334e = j16;
        this.f154335f = j17;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$2");
        g4.e(this.f154336g.f154404d).onDataAvailable(this.f154333d, this.f154334e, this.f154335f);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.SnsAdStreamVideoProxy$1$2");
    }
}
