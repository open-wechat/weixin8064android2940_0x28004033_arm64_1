package pp0;

import androidx.lifecycle.k0;
import com.tencent.maas.base.MJID;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import ph5.n0;
import pq0.q;
import rq0.pb;

/* loaded from: classes6.dex */
public final class e implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f329355d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f329356e;

    public e(a aVar, o oVar) {
        this.f329355d = aVar;
        this.f329356e = oVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        NarrationSegment narrationSegment;
        dq0.e eVar = (dq0.e) obj;
        kotlin.jvm.internal.o.d(eVar);
        this.f329355d.setTextStyleState$plugin_mj_template_release(eVar);
        dq0.m mVar = eVar.f215434c;
        boolean z16 = mVar instanceof dq0.h;
        o oVar = this.f329356e;
        if (z16) {
            kotlinx.coroutines.l.d(oVar.getMainScope(), null, null, new d(oVar, null), 3, null);
            return;
        }
        if (mVar instanceof dq0.i) {
            if (oVar.H.isShowing()) {
                oVar.H.dismiss();
                return;
            }
            return;
        }
        if (mVar instanceof dq0.j) {
            return;
        }
        if (!(mVar instanceof dq0.k ? true : mVar instanceof dq0.l) || (narrationSegment = oVar.F) == null) {
            return;
        }
        dq0.d dVar = (dq0.d) n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
        if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
            String str = dVar.f215428a.f29674b;
            pb pbVarL3 = oVar.L3();
            MJID mjid = narrationSegment.f29972a;
            kotlin.jvm.internal.o.f(mjid, "getSegmentID(...)");
            q qVarH4 = pbVarL3.h4(mjid);
            if (qVarH4 == null) {
                return;
            }
            kotlin.jvm.internal.o.d(str);
            qVarH4.L(str);
            oVar.L3().Q3(qVarH4);
            dq0.b bVar = oVar.B;
            oVar.B = bVar != null ? dq0.b.a(bVar, null, str, null, null, null, 29, null) : null;
            kotlinx.coroutines.l.d(oVar.getMainScope(), null, null, new k(oVar, null), 3, null);
            oVar.r4(narrationSegment);
        }
    }
}
