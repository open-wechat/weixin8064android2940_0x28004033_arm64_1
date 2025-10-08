package sp0;

import android.content.res.Resources;
import js0.i3;
import js0.j3;
import js0.m7;
import ph5.n0;

/* loaded from: classes6.dex */
public final class d implements uq0.m {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ g f357832a;

    public d(g gVar) {
        this.f357832a = gVar;
    }

    @Override // uq0.m
    public void a(int i16) throws Resources.NotFoundException {
        g gVar = this.f357832a;
        vp0.d dVar = (vp0.d) n0.Y(gVar.D, i16);
        if (dVar != null) {
            a aVar = gVar.C;
            if (aVar != null) {
                r rVar = ((q) aVar).f357854a;
                vp0.c cVar = dVar.f385296b;
                rVar.A = cVar;
                int iOrdinal = cVar.ordinal();
                if (iOrdinal == 0) {
                    m7 m7Var = (m7) rVar.E3().O3();
                    kotlinx.coroutines.l.d(m7Var.ga(), null, null, new i3(m7Var, null), 3, null);
                } else if (iOrdinal == 1) {
                    m7 m7Var2 = (m7) rVar.E3().O3();
                    kotlinx.coroutines.l.d(m7Var2.ga(), null, null, new j3(m7Var2, null), 3, null);
                }
            }
            gVar.getViewPager().setCurrentItem(i16, false);
        }
    }

    @Override // uq0.m
    public void b(int i16) {
    }
}
