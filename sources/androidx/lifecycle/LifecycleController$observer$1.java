package androidx.lifecycle;

import kotlin.Metadata;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n\u00a2\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"Landroidx/lifecycle/y;", oa.b.SOURCE, "Landroidx/lifecycle/m;", "<anonymous parameter 1>", "Loh5/f0;", "onStateChanged", "(Landroidx/lifecycle/y;Landroidx/lifecycle/m;)V", "<anonymous>"}, k = 3, mv = {1, 4, 1})
/* loaded from: classes3.dex */
final class LifecycleController$observer$1 implements v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q2 f7255d;

    public LifecycleController$observer$1(p pVar, q2 q2Var) {
        this.f7255d = q2Var;
    }

    @Override // androidx.lifecycle.v
    public final void onStateChanged(y source, m mVar) {
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(mVar, "<anonymous parameter 1>");
        o lifecycle = source.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle, "source.lifecycle");
        if (lifecycle.b() == n.DESTROYED) {
            o2.a(this.f7255d, null, 1, null);
            throw null;
        }
        o lifecycle2 = source.getLifecycle();
        kotlin.jvm.internal.o.f(lifecycle2, "source.lifecycle");
        lifecycle2.b();
        throw null;
    }
}
