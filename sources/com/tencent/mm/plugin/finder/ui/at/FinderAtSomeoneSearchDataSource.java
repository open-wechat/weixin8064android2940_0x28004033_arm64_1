package com.tencent.mm.plugin.finder.ui.at;

import androidx.lifecycle.l0;
import bv4.n0;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.q3;
import kotlin.Metadata;
import nt0.w1;
import pb3.v0;
import zk5.k0;

@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u00012\u00020\u0004:\u0001\tB\u0007\u00a2\u0006\u0004\b\u0007\u0010\bJ\b\u0010\u0006\u001a\u00020\u0005H\u0007\u00a8\u0006\n"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/at/FinderAtSomeoneSearchDataSource;", "Lqb3/b;", "Lcom/tencent/mm/plugin/finder/ui/at/s;", "", "Landroidx/lifecycle/x;", "Loh5/f0;", "destroy", "<init>", "()V", "com/tencent/mm/plugin/finder/ui/at/t", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderAtSomeoneSearchDataSource extends qb3.b implements androidx.lifecycle.x {

    /* renamed from: d */
    public final oh5.g f121208d = oh5.h.a(u.f121246d);

    /* renamed from: e */
    public fs2.c f121209e;

    @Override // qb3.b
    public kotlinx.coroutines.flow.j d(us4.i scope, v0 dataRequest) {
        kotlin.jvm.internal.o.g(scope, "scope");
        kotlin.jvm.internal.o.g(dataRequest, "dataRequest");
        k0 k0Var = new k0();
        fs2.t tVar = new fs2.t();
        tVar.f233111c = (String) dataRequest.f326491e;
        tVar.f233110b = 64;
        tVar.f233115g = new int[]{131072, 131081};
        tVar.f233122n = (q3) ((oh5.n) this.f121208d).getValue();
        tVar.f233121m = new t(this, dataRequest, k0Var);
        tVar.f233118j.add(w1.s());
        if (this.f121209e != null) {
            ((d0) ((es2.z) n0.c(es2.z.class))).ma(this.f121209e);
        }
        this.f121209e = ((d0) ((es2.z) n0.c(es2.z.class))).ob(2, tVar);
        return new kotlinx.coroutines.flow.r(k0Var);
    }

    @l0(androidx.lifecycle.m.ON_DESTROY)
    public final void destroy() {
        if (this.f121209e != null) {
            ((d0) ((es2.z) n0.c(es2.z.class))).ma(this.f121209e);
        }
        this.f121209e = null;
    }

    @Override // qb3.b
    public void e() {
        if (this.f121209e != null) {
            ((d0) ((es2.z) n0.c(es2.z.class))).ma(this.f121209e);
        }
    }
}
