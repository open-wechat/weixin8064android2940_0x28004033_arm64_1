package com.tencent.mm.pluginsdk.ui.chat;

import com.tencent.mm.R;
import com.tencent.mm.ui.oj;

/* loaded from: classes7.dex */
public class a1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f179857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b1 f179858e;

    public a1(b1 b1Var, String str) {
        this.f179858e = b1Var;
        this.f179857d = str;
    }

    @Override // java.lang.Runnable
    public void run() throws Throwable {
        b1 b1Var = this.f179858e;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(b1Var.f179888e.f179915a, 1, 2);
        c1 c1Var = b1Var.f179888e;
        o3Var.q(c1Var.f179915a.getResources().getString(R.string.o6q));
        oj.o0(o3Var.C.getPaint(), 0.8f);
        ey4.a aVar = new ey4.a();
        aVar.s(this.f179857d);
        in.y yVar = new in.y();
        ey4.a aVar2 = yVar.f271204c;
        yVar.f271204c = aVar;
        yVar.c(aVar2, aVar);
        o3Var.j(yVar.a(c1Var.f179915a));
        o3Var.m(c1Var.f179916b.getResources().getString(R.string.f46319sg), c1Var.f179916b.getResources().getString(R.string.f46523ya));
        y0 y0Var = new y0(this, o3Var);
        z0 z0Var = new z0(this, o3Var);
        o3Var.D = y0Var;
        o3Var.E = z0Var;
        o3Var.A();
    }
}
