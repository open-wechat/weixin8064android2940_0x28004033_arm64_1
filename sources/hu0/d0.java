package hu0;

import java.lang.ref.WeakReference;
import kotlin.Result;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class d0 implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeakReference f264885d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.x0 f264886e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.q f264887f;

    public d0(WeakReference weakReference, kotlinx.coroutines.x0 x0Var, kotlinx.coroutines.q qVar) {
        this.f264885d = weakReference;
        this.f264886e = x0Var;
        this.f264887f = qVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        g2 g2Var;
        g2 g2Var2;
        j1 j1Var = (j1) obj;
        int iOrdinal = j1Var.f264993a.ordinal();
        WeakReference weakReference = this.f264885d;
        if (iOrdinal != 2) {
            if (iOrdinal != 9) {
                kotlinx.coroutines.y0.e(this.f264886e, null, 1, null);
                ((kotlinx.coroutines.r) this.f264887f).resumeWith(Result.m311constructorimpl(j1Var));
            } else if (weakReference != null && (g2Var2 = (g2) weakReference.get()) != null) {
                g2Var2.c(j1Var);
            }
        } else if (weakReference != null && (g2Var = (g2) weakReference.get()) != null) {
            g2Var.b(j1Var);
        }
        return oh5.f0.f319900a;
    }
}
