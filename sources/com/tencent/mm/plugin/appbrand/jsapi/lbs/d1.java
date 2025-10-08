package com.tencent.mm.plugin.appbrand.jsapi.lbs;

import android.os.Message;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public class d1 extends gt4.c {

    /* renamed from: d */
    public final /* synthetic */ f1 f76619d;

    public d1(f1 f1Var) {
        this.f76619d = f1Var;
    }

    @Override // gt4.c
    public void a() {
        m2.j("MicroMsg.RuntimeLocationUpdateStateManager", "enter stateSuspend", null);
        e1 e1Var = this.f76619d.f76633r;
        if (e1Var != null) {
            e1Var.a("StateSuspend");
        }
    }

    @Override // gt4.c
    public boolean c(Message message) {
        int i16 = message.what;
        f1 f1Var = this.f76619d;
        if (2 == i16) {
            f1Var.p(f1Var.f76634s);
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
        return this.f76619d.f255856d + "$StateSuspend";
    }
}
