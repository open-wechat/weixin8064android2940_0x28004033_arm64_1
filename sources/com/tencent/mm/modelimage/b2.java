package com.tencent.mm.modelimage;

/* loaded from: classes7.dex */
public class b2 extends com.tencent.mm.app.k2 {
    public b2(c2 c2Var) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            c2.aa().getClass();
            System.currentTimeMillis();
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            ol.j.f320412g.a(new a2(this));
            c2.aa().getClass();
            System.currentTimeMillis();
        }
    }
}
