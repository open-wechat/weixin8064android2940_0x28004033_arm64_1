package com.tencent.luggage.game.jsapi.keyboard;

import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.t8;

/* loaded from: classes8.dex */
public class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t8 f28738d;

    public f(g gVar, t8 t8Var) {
        this.f28738d = t8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        pd.d dVarN;
        p5 p5VarL0 = this.f28738d.l0();
        if (p5VarL0 == null || (dVarN = pd.d.N(p5VarL0.F)) == null) {
            return;
        }
        dVarN.z();
    }
}
