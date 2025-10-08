package pi3;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class i0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f327596d;

    public i0(n0 n0Var) {
        this.f327596d = n0Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new h0((ArrayList) obj, this.f327596d, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }
}
