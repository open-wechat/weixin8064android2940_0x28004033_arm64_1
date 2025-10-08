package androidx.lifecycle;

import kotlin.Metadata;
import kotlinx.coroutines.u2;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2 = {"Landroidx/lifecycle/LifecycleCoroutineScopeImpl;", "Landroidx/lifecycle/q;", "Landroidx/lifecycle/v;", "Landroidx/lifecycle/o;", "lifecycle", "Lth5/l;", "coroutineContext", "<init>", "(Landroidx/lifecycle/o;Lth5/l;)V", "lifecycle-runtime-ktx_release"}, k = 1, mv = {1, 4, 1})
/* loaded from: classes4.dex */
public final class LifecycleCoroutineScopeImpl extends q implements v {

    /* renamed from: d */
    public final o f7256d;

    /* renamed from: e */
    public final th5.l f7257e;

    public LifecycleCoroutineScopeImpl(o lifecycle, th5.l coroutineContext) {
        kotlin.jvm.internal.o.g(lifecycle, "lifecycle");
        kotlin.jvm.internal.o.g(coroutineContext, "coroutineContext");
        this.f7256d = lifecycle;
        this.f7257e = coroutineContext;
        if (lifecycle.b() == n.DESTROYED) {
            u2.c(coroutineContext, null, 1, null);
        }
    }

    @Override // kotlinx.coroutines.x0
    /* renamed from: getCoroutineContext, reason: from getter */
    public th5.l getF7257e() {
        return this.f7257e;
    }

    @Override // androidx.lifecycle.v
    public void onStateChanged(y source, m event) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(event, "event");
        o oVar = this.f7256d;
        if (oVar.b().compareTo(n.DESTROYED) <= 0) {
            oVar.c(this);
            u2.c(this.f7257e, null, 1, null);
        }
    }
}
