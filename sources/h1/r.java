package h1;

import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ t1.i0 f257657d;

    public r(t1.i0 i0Var) {
        this.f257657d = i0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        y0.m mVar = (y0.m) obj;
        boolean z16 = mVar instanceof y0.i;
        t1.i0 i0Var = this.f257657d;
        if (z16) {
            i0Var.add(mVar);
        } else if (mVar instanceof y0.j) {
            i0Var.remove(((y0.j) mVar).f428554a);
        } else if (mVar instanceof y0.d) {
            i0Var.add(mVar);
        } else if (mVar instanceof y0.e) {
            i0Var.remove(((y0.e) mVar).f428548a);
        } else if (mVar instanceof y0.r) {
            i0Var.add(mVar);
        } else if (mVar instanceof y0.s) {
            i0Var.remove(((y0.s) mVar).f428563a);
        } else if (mVar instanceof y0.q) {
            i0Var.remove(((y0.q) mVar).f428561a);
        }
        return oh5.f0.f319900a;
    }
}
