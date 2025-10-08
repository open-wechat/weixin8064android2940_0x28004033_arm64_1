package com.tencent.mm.plugin.appbrand.widget.input;

import java.lang.ref.WeakReference;
import java.util.Map;

/* loaded from: classes12.dex */
public class y implements q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ p0 f86458a;

    public y(p0 p0Var) {
        this.f86458a = p0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.q3
    public void a(int i16) {
        d4 d4Var;
        p0 p0Var = this.f86458a;
        if (i16 == 2) {
            p0Var.f86337m = o0.PANEL_HIDDEN;
            p0.j(p0Var);
            p0Var.f86337m = null;
            return;
        }
        if (i16 == 0 && (d4Var = p0Var.f86341q) != null) {
            d4Var.requestFocus();
        }
        p0Var.p();
        WeakReference weakReference = p0Var.f86339o;
        if (weakReference == null || weakReference.get() == null) {
            return;
        }
        com.tencent.mm.plugin.appbrand.page.p5 p5Var = (com.tencent.mm.plugin.appbrand.page.p5) p0Var.f86339o.get();
        d4 d4Var2 = p0Var.f86341q;
        Map map = q1.f86370d;
        if (p5Var == null) {
            return;
        }
        zc1.k0.b(new n1(p5Var, d4Var2));
    }
}
