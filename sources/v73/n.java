package v73;

import com.tencent.mm.app.q2;
import rg0.j1;

/* loaded from: classes9.dex */
public class n extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            rg0.m.s();
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (rg0.m.s()) {
                return;
            }
            ol.j.f320412g.a(new m(this));
        }
    }
}
