package aw0;

/* loaded from: classes7.dex */
public class k2 extends com.tencent.mm.app.k2 {
    public k2(m2 m2Var) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            rg0.m.s();
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (rg0.j1.a() && rg0.j1.b().f345558p) {
            rg0.j1.b();
            if (rg0.m.s()) {
                return;
            }
            ol.j.f320412g.a(new j2(this));
        }
    }
}
