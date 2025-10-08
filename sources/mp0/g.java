package mp0;

import androidx.lifecycle.k0;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes6.dex */
public final class g implements k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a f306106d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n f306107e;

    public g(a aVar, n nVar) {
        this.f306106d = aVar;
        this.f306107e = nVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        dq0.b bVarA;
        dq0.e eVar = (dq0.e) obj;
        o.d(eVar);
        this.f306106d.setTextStyleState(eVar);
        dq0.m mVar = eVar.f215434c;
        boolean z16 = mVar instanceof dq0.h;
        n nVar = this.f306107e;
        if (z16) {
            kotlinx.coroutines.l.d(nVar.getMainScope(), null, null, new f(nVar, null), 3, null);
            return;
        }
        if (mVar instanceof dq0.i) {
            if (nVar.C.isShowing()) {
                nVar.C.dismiss();
                return;
            }
            return;
        }
        if (mVar instanceof dq0.j) {
            return;
        }
        if (mVar instanceof dq0.k ? true : mVar instanceof dq0.l) {
            nVar.getClass();
            dq0.d dVar = (dq0.d) n0.Y(eVar.f215432a, eVar.f215433b.f215441b);
            if (lo0.i.f298887f == (dVar != null ? dVar.f215429b : null)) {
                String str = dVar.f215428a.f29674b;
                pq0.o oVar = nVar.A;
                if (oVar != null) {
                    o.d(str);
                    oVar.F(str);
                }
                dq0.b bVar = nVar.f306119z;
                if (bVar != null) {
                    o.d(str);
                    bVarA = dq0.b.a(bVar, null, str, null, null, null, 29, null);
                } else {
                    bVarA = null;
                }
                nVar.f306119z = bVarA;
                kotlinx.coroutines.l.d(nVar.getMainScope(), null, null, new l(nVar, null), 3, null);
            }
        }
    }
}
