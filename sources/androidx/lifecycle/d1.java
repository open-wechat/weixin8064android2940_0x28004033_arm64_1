package androidx.lifecycle;

import kotlinx.coroutines.b3;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;

/* loaded from: classes4.dex */
public abstract class d1 {
    public static final kotlinx.coroutines.x0 a(c1 viewModelScope) {
        kotlin.jvm.internal.o.g(viewModelScope, "$this$viewModelScope");
        kotlinx.coroutines.x0 x0Var = (kotlinx.coroutines.x0) viewModelScope.getTag("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY");
        if (x0Var != null) {
            return x0Var;
        }
        Object objA = r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = p1.f293214a;
        Object tagIfAbsent = viewModelScope.setTagIfAbsent("androidx.lifecycle.ViewModelCoroutineScope.JOB_KEY", new e(((b3) objA).plus(((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h)));
        kotlin.jvm.internal.o.f(tagIfAbsent, "setTagIfAbsent(\n        \u2026Main.immediate)\n        )");
        return (kotlinx.coroutines.x0) tagIfAbsent;
    }
}
