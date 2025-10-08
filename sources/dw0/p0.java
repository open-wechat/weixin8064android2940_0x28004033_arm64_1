package dw0;

import com.tencent.mm.app.k2;
import rg0.j1;

/* loaded from: classes7.dex */
public class p0 extends k2 {
    public p0(r0 r0Var) {
    }

    @Override // com.tencent.mm.app.l2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            rg0.m.s();
        }
    }

    @Override // com.tencent.mm.app.l2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            ol.j.f320412g.a(new o0(this));
        }
    }
}
