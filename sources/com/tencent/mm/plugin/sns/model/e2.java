package com.tencent.mm.plugin.sns.model;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f154382d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f2 f154383e;

    public e2(f2 f2Var, Object[] objArr) {
        this.f154383e = f2Var;
        this.f154382d = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.model.MagicAsyncTask$1");
        Object[] objArr = this.f154382d;
        f2 f2Var = this.f154383e;
        Object objA = f2Var.a(objArr);
        SnsMethodCalculate.markStartTimeMs("access$000", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
        com.tencent.mm.sdk.platformtools.q3 q3Var = f2Var.f154399b;
        SnsMethodCalculate.markEndTimeMs("access$000", "com.tencent.mm.plugin.sns.model.MagicAsyncTask");
        q3Var.post(new d2(this, objA));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.model.MagicAsyncTask$1");
    }
}
