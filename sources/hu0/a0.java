package hu0;

import java.lang.ref.WeakReference;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class a0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f264854d;

    public a0(WeakReference weakReference) {
        this.f264854d = weakReference;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        j1 j1Var = (j1) obj;
        m0 m0Var = (m0) this.f264854d.get();
        if (m0Var != null) {
            m0Var.a(j1Var);
        }
        return oh5.f0.f319900a;
    }
}
