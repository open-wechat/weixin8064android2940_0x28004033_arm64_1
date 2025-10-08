package hu0;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f265076d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n0 f265077e;

    public s0(c1 c1Var, n0 n0Var) {
        this.f265076d = c1Var;
        this.f265077e = n0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        n0 task = this.f265077e;
        kotlin.jvm.internal.o.f(task, "$task");
        Object objJ3 = c1.J3(this.f265076d, (j1) obj, task, continuation);
        return objJ3 == uh5.a.f373049d ? objJ3 : oh5.f0.f319900a;
    }
}
