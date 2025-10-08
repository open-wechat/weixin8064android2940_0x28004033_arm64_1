package com.tencent.mm.plugin.appbrand.jsapi;

import com.tencent.mm.R;

/* loaded from: classes15.dex */
public class g7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k7 f76450d;

    public g7(k7 k7Var) {
        this.f76450d = k7Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        l7 l7Var = this.f76450d.f76561g;
        u7 u7Var = l7Var.f76587l;
        String str = l7Var.f76581f;
        String str2 = l7Var.f76579d;
        String str3 = l7Var.f76582g;
        String str4 = l7Var.f76583h;
        String str5 = l7Var.f76584i;
        com.tencent.mm.plugin.appbrand.t8 t8Var = l7Var.f76576a;
        int i16 = l7Var.f76577b;
        u7Var.getClass();
        tw4.e1.B(t8Var.getF139119d(), t8Var.getF139119d().getString(R.string.a2f), "", t8Var.getF139119d().getString(R.string.f46059kh), t8Var.getF139119d().getString(R.string.f46052ka), false, new n7(u7Var, t8Var, str2, str, str3, str4, str5, i16), new o7(u7Var, t8Var, i16));
    }
}
