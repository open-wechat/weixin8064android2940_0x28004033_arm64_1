package pi3;

import java.util.ArrayList;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class c2 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f327544d;

    public c2(q2 q2Var) {
        this.f327544d = q2Var;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        Object objG = kotlinx.coroutines.l.g(kotlinx.coroutines.internal.b0.f293133a, new b2((ArrayList) obj, this.f327544d, null), continuation);
        return objG == uh5.a.f373049d ? objG : oh5.f0.f319900a;
    }
}
