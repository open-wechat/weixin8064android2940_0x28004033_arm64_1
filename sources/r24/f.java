package r24;

import com.tencent.mm.app.q2;
import ol.j;
import rg0.j1;
import rg0.m;

/* loaded from: classes7.dex */
public class f extends q2 {
    @Override // com.tencent.mm.app.r2
    public void onAppBackground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            m.s();
        }
    }

    @Override // com.tencent.mm.app.r2
    public void onAppForeground(String str) {
        if (j1.a() && j1.b().f345558p) {
            j1.b();
            if (m.s()) {
                return;
            }
            j.f320412g.a(new e(this));
        }
    }
}
