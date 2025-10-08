package hu0;

import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f265135d;

    public w(WeakReference weakReference) {
        this.f265135d = weakReference;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        j1 j1Var = (j1) obj;
        m0 m0Var = (m0) this.f265135d.get();
        if (m0Var != null) {
            m0Var.a(j1Var);
        }
        return oh5.f0.f319900a;
    }
}
