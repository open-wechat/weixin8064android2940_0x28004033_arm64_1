package com.tencent.mm.plugin.wallet.balance.model.lqt;

import android.app.Activity;

/* loaded from: classes10.dex */
public class e1 {

    /* renamed from: a, reason: collision with root package name */
    public final z0 f167601a;

    public e1(Activity activity) {
        this.f167601a = (z0) new y55.i().a(activity, z0.class);
    }

    public void a(d1 d1Var, c1 c1Var) {
        z0 z0Var = this.f167601a;
        if (z0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e("LqtDetailInteractorGlueApiHelper", "interactorGlueApi == null || interactorGlueApi.fetchLqtDetail == null", null);
            return;
        }
        ((e65.q) z0Var.f167729b.b().s(new b1(this, d1Var))).p(new a1(this, c1Var));
    }
}
