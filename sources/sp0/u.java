package sp0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.segments.FancyTextSegment;
import com.tencent.mm.mj_publisher.finder.widgets.MJEditText;

/* loaded from: classes6.dex */
public final class u implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t f357859d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d0 f357860e;

    public u(t tVar, d0 d0Var) {
        this.f357859d = tVar;
        this.f357860e = d0Var;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        vp0.e eVar = (vp0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f357859d.setFancyTextUiState(eVar);
        d0 d0Var = this.f357860e;
        d0Var.getClass();
        vp0.k kVar = eVar.f385300c;
        if ((kVar instanceof vp0.h) || (kVar instanceof vp0.j)) {
            MJID mjid = d0Var.C;
            pq0.h hVarC4 = mjid == null ? null : d0Var.L3().c4(mjid);
            if (hVarC4 == null) {
                return;
            }
            vp0.a aVarB = qo0.e.b(eVar);
            if (lo0.i.f298887f == (aVarB != null ? aVarB.f385286b : null)) {
                String str = aVarB.f385285a.f29674b;
                kotlin.jvm.internal.o.f(str, "getMaterialID(...)");
                FancyTextSegment fancyTextSegment = hVarC4.f329822p;
                fancyTextSegment.getClass();
                Boolean boolJ0 = Boolean.FALSE;
                Timeline timelineD = fancyTextSegment.D();
                if (timelineD != null) {
                    boolJ0 = FancyTextSegment.J0(fancyTextSegment, str, timelineD);
                }
                if (!boolJ0.booleanValue()) {
                    return;
                } else {
                    d0Var.J3().Q3(hVarC4.f329847a, null);
                }
            }
            t tVar = (t) d0Var.f65158w;
            MJEditText editText = tVar != null ? tVar.getEditText() : null;
            if (editText == null) {
                return;
            }
            editText.setHint(d0Var.g4());
        }
    }
}
