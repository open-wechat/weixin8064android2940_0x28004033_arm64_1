package r82;

import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class b1 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343140d;

    public b1(o2 o2Var) {
        this.f343140d = o2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        ae2.a0 a0Var = (ae2.a0) obj;
        boolean z16 = a0Var instanceof ae2.b0;
        o2 o2Var = this.f343140d;
        if (z16) {
            o2Var.O3(((ae2.b0) a0Var).f2585a.f2660a);
        } else {
            o2Var.r4();
        }
        return oh5.f0.f319900a;
    }
}
