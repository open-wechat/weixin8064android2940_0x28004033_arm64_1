package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class b1 extends gt4.c {

    /* renamed from: d */
    public final /* synthetic */ f1 f76610d;

    public b1(f1 f1Var) {
        this.f76610d = f1Var;
    }

    @Override // gt4.c
    public void a() {
        m2.j("MicroMsg.RuntimeLocationUpdateStateManager", "enter stateNotListening", null);
        cd1.c cVar = (cd1.c) uc.f.a(cd1.c.class);
        f1 f1Var = this.f76610d;
        ((se.e) cVar).h(f1Var.f76629n, f1Var.f76627i, f1Var.f76628m);
        this.f76610d.f76631p = false;
        e1 e1Var = this.f76610d.f76633r;
        if (e1Var != null) {
            e1Var.a("StateNotListening");
        }
    }

    @Override // gt4.c
    public boolean c(Message message) {
        int i16 = message.what;
        f1 f1Var = this.f76610d;
        if (1 == i16) {
            f1Var.p(f1Var.f76635t);
            return true;
        }
        if (4 != i16) {
            return false;
        }
        f1Var.p(f1Var.f76635t);
        return true;
    }

    @Override // gt4.c, gt4.a
    public String getName() {
        return this.f76610d.f255856d + "$StateListening";
    }
}
