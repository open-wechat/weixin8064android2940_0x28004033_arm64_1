package h1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class d3 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1.i0 f257397d;

    public d3(t1.i0 i0Var) {
        this.f257397d = i0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        y0.m mVar = (y0.m) obj;
        boolean z16 = mVar instanceof y0.r;
        t1.i0 i0Var = this.f257397d;
        if (z16) {
            i0Var.add(mVar);
        } else if (mVar instanceof y0.s) {
            i0Var.remove(((y0.s) mVar).f428563a);
        } else if (mVar instanceof y0.q) {
            i0Var.remove(((y0.q) mVar).f428561a);
        } else if (mVar instanceof y0.b) {
            i0Var.add(mVar);
        } else if (mVar instanceof y0.c) {
            i0Var.remove(((y0.c) mVar).f428547a);
        } else if (mVar instanceof y0.a) {
            i0Var.remove(((y0.a) mVar).f428546a);
        }
        return oh5.f0.f319900a;
    }
}
