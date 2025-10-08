package com.tencent.mm.plugin.game.luggage.page;

import android.app.Activity;
import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class j0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k0 f131492d;

    public j0(k0 k0Var) {
        this.f131492d = k0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        k0 k0Var = this.f131492d;
        x0 x0Var = k0Var.f131493a;
        if (x0Var.M1) {
            x0Var.M1 = false;
            if (((Activity) x0Var.f443406d).isFinishing()) {
                return;
            }
            x0 x0Var2 = k0Var.f131493a;
            x0Var2.N1 = true;
            zc.w wVar = ((zc.u) x0Var2.f443408f).f443449a;
            String strS = x0Var2.s();
            Bundle bundle = x0Var2.f443453n;
            zc.k kVarA = wVar.f443462g.a(strS, bundle);
            if (kVarA == null) {
                m2.e("LuggagePageContainer", "No page specified for url %s", strS);
                return;
            }
            kVarA.b(strS, bundle);
            wVar.f443458c.postDelayed(new zc.q(wVar, kVarA), 500L);
        }
    }
}
