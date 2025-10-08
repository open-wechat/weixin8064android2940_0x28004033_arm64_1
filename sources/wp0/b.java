package wp0;

import android.content.res.Resources;
import androidx.viewpager.widget.ViewPager;
import ph5.n0;

/* loaded from: classes6.dex */
public final class b implements uq0.m {

    /* renamed from: a */
    public final /* synthetic */ c f394125a;

    public b(c cVar) {
        this.f394125a = cVar;
    }

    @Override // uq0.m
    public void a(int i16) throws Resources.NotFoundException {
        c cVar = this.f394125a;
        xo0.e eVar = (xo0.e) n0.Y(cVar.f394126J, i16);
        if (eVar != null) {
            a aVar = cVar.L;
            if (aVar != null) {
                q qVar = ((o) aVar).f394149a;
                xo0.d dVar = eVar.f425700b;
                qVar.f394151z = dVar;
                if (dVar == xo0.d.f425696d) {
                    qVar.g4();
                }
            }
            ViewPager viewPager = cVar.I;
            if (viewPager != null) {
                viewPager.setCurrentItem(i16, false);
            } else {
                kotlin.jvm.internal.o.o("viewPager");
                throw null;
            }
        }
    }

    @Override // uq0.m
    public void b(int i16) {
    }
}
