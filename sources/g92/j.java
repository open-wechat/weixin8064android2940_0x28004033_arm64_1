package g92;

import com.tencent.mm.plugin.finder.live.view.k0;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import ld2.u;
import qb2.nc;

/* loaded from: classes13.dex */
public final class j extends pj0.d {

    /* renamed from: f */
    public final a f236864f;

    public j(a action) {
        o.g(action, "action");
        this.f236864f = action;
    }

    @Override // pj0.d
    public void a() {
        i iVar = new i(this);
        c cVar = (c) this.f236864f;
        cVar.getClass();
        cVar.f236847b++;
        k0 k0Var = nc.f334687d;
        if (k0Var != null) {
            o0 o0Var = p1.f293214a;
            u.o(k0Var, b0.f293133a, null, new b(cVar, iVar, null), 2, null);
        }
    }

    @Override // pj0.d
    public String d() {
        c cVar = (c) this.f236864f;
        return "id_" + cVar.f236852d + '_' + cVar.f236853e + '_' + cVar.f236854f;
    }
}
