package ds1;

import ht4.x0;
import ht4.y0;
import rg0.j1;

/* loaded from: classes7.dex */
public final class c implements x0 {

    /* renamed from: d */
    public static final c f215734d = new c();

    @Override // ht4.x0
    public final void g(int i16, y0 y0Var, Object obj) {
        if (j1.a() && i16 == 5) {
            String str = obj instanceof String ? (String) obj : null;
            boolean z16 = false;
            if (str != null) {
                if (!(str.length() == 0)) {
                    z16 = true;
                }
            }
            b.b(true ^ z16);
        }
    }
}
