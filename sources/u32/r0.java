package u32;

import android.view.View;

/* loaded from: classes2.dex */
public final class r0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ w0 f369457d;

    /* renamed from: e */
    public final /* synthetic */ c75.s0 f369458e;

    public r0(w0 w0Var, c75.s0 s0Var) {
        this.f369457d = w0Var;
        this.f369458e = s0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View itemView = this.f369458e.itemView;
        kotlin.jvm.internal.o.f(itemView, "itemView");
        w0.n(this.f369457d, itemView);
    }
}
