package sf1;

import tf1.l;
import tq4.jg;
import tq4.kg;
import tq4.rh;
import zq.n;
import zq.o;

/* loaded from: classes11.dex */
public final class f extends ma5.c implements tf1.j {
    public f(e eVar) {
    }

    @Override // tf1.j
    public void onAuthResponse(final jg jgVar, final kg kgVar, final boolean z16) {
        y(new g(this, jgVar, kgVar, z16));
        zq.g.b(l.class, new o() { // from class: sf1.f$$a
            @Override // zq.o
            public final boolean a(n nVar) {
                ((l) nVar).onAuthResponse(jgVar, kgVar, z16);
                return false;
            }
        });
    }

    @Override // tf1.j
    public void onRegResponse(final rh rhVar, final String str, final int i16, final String str2, final String str3, final int i17) {
        y(new h(this, rhVar, str, i16, str2, str3, i17));
        zq.g.b(l.class, new o() { // from class: sf1.f$$b
            @Override // zq.o
            public final boolean a(n nVar) {
                ((l) nVar).onRegResponse(rhVar, str, i16, str2, str3, i17);
                return false;
            }
        });
    }
}
