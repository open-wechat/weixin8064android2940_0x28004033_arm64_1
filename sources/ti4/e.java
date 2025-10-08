package ti4;

import com.tencent.mm.sdk.coroutines.LifecycleScope;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;

/* loaded from: classes6.dex */
public final class e implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LifecycleScope f364803d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f364804e;

    public e(LifecycleScope lifecycleScope, l lVar) {
        this.f364803d = lifecycleScope;
        this.f364804e = lVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        LifecycleScope lifecycleScope = this.f364803d;
        o0 o0Var = p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleScope, kotlinx.coroutines.internal.b0.f293133a, null, new d(this.f364804e, (String) obj, null), 2, null);
        return oh5.f0.f319900a;
    }
}
