package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class c1 extends gt4.c {

    /* renamed from: d */
    public final /* synthetic */ f1 f76612d;

    public c1(f1 f1Var) {
        this.f76612d = f1Var;
    }

    @Override // gt4.c
    public void a() {
        m2.j("MicroMsg.RuntimeLocationUpdateStateManager", "enter stateListening", null);
        cd1.c cVar = (cd1.c) uc.f.a(cd1.c.class);
        f1 f1Var = this.f76612d;
        ((se.e) cVar).f(f1Var.f76629n, f1Var.f76627i, f1Var.f76628m);
        this.f76612d.f76631p = true;
        e1 e1Var = this.f76612d.f76633r;
        if (e1Var != null) {
            e1Var.a("StateListening");
        }
    }

    @Override // gt4.c
    public void b() {
        cd1.c cVar = (cd1.c) uc.f.a(cd1.c.class);
        f1 f1Var = this.f76612d;
        ((se.e) cVar).h(f1Var.f76629n, f1Var.f76627i, f1Var.f76628m);
        this.f76612d.f76631p = false;
        e1 e1Var = this.f76612d.f76633r;
        if (e1Var != null) {
            e1Var.a("StateNotListening");
        }
    }

    @Override // gt4.c
    public boolean c(Message message) {
        int i16 = message.what;
        f1 f1Var = this.f76612d;
        if (2 == i16) {
            f1Var.p(f1Var.f76634s);
            return true;
        }
        if (3 != i16) {
            return false;
        }
        f1Var.p(f1Var.f76636u);
        return true;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return this.f76612d.f255856d + "$StateNotListening";
    }
}
