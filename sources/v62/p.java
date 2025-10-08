package v62;

import qb2.l0;
import r62.q;
import wq4.g21;

/* loaded from: classes3.dex */
public final class p extends q {

    /* renamed from: a, reason: collision with root package name */
    public final tb2.e f379317a;

    public p(tb2.e liveContext) {
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f379317a = liveContext;
    }

    @Override // r62.q
    public boolean b(r62.b respWrapper) {
        kotlin.jvm.internal.o.g(respWrapper, "respWrapper");
        g21 g21Var = respWrapper.f342815a;
        l0.f334580a.a(this.f379317a, g21Var != null ? g21Var.getList(15) : null, false);
        return true;
    }
}
