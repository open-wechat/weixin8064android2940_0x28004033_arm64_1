package d35;

import android.view.View;

/* loaded from: classes.dex */
public final class a2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x25.g0 f207809d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l2 f207810e;

    public a2(x25.g0 g0Var, l2 l2Var) {
        this.f207809d = g0Var;
        this.f207810e = l2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view;
        pb3.t0 t0Var;
        for (di5.a aVar : this.f207809d.f419591b) {
            if (aVar != null && (view = (View) aVar.invoke()) != null && (t0Var = this.f207810e.f207915h) != null) {
                t0Var.K(view, view.hashCode(), true);
            }
        }
    }
}
