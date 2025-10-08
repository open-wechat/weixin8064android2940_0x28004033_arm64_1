package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class t1 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f154923d;

    /* renamed from: e */
    public final /* synthetic */ u1 f154924e;

    public t1(u1 u1Var, String str) {
        this.f154924e = u1Var;
        this.f154923d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$5$1");
        String str = this.f154923d;
        new g2(pw3.x0.y(0, str), str, this.f154924e.f154937d).d("");
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2$5$1");
    }
}
