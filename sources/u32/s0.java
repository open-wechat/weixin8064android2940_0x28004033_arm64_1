package u32;

import android.view.View;

/* loaded from: classes2.dex */
public final class s0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f369477d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369478e;

    public s0(w0 w0Var, c75.s0 s0Var) {
        this.f369477d = w0Var;
        this.f369478e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View itemView = this.f369478e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        w0.n(this.f369477d, itemView);
    }
}
