package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class d2 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object f154351d;

    /* renamed from: e */
    public final /* synthetic */ e2 f154352e;

    public d2(e2 e2Var, Object obj) {
        this.f154352e = e2Var;
        this.f154351d = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.MagicAsyncTask$1$1");
        this.f154352e.f154383e.c(this.f154351d);
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.MagicAsyncTask$1$1");
    }
}
