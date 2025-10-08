package bf;

import android.content.DialogInterface;
import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes8.dex */
public final class a2 implements DialogInterface.OnDismissListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c2 f14853d;

    public a2(c2 c2Var) {
        this.f14853d = c2Var;
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        c2 c2Var = this.f14853d;
        ViewTreeObserver viewTreeObserver = c2Var.f14889s;
        if (viewTreeObserver != null) {
            kotlin.jvm.internal.o.d(viewTreeObserver);
            if (!viewTreeObserver.isAlive()) {
                View view = c2Var.f14888r;
                kotlin.jvm.internal.o.d(view);
                c2Var.f14889s = view.getViewTreeObserver();
            }
            ViewTreeObserver viewTreeObserver2 = c2Var.f14889s;
            kotlin.jvm.internal.o.d(viewTreeObserver2);
            viewTreeObserver2.removeOnGlobalLayoutListener(c2Var);
            c2Var.f14889s = null;
        }
        c2Var.f14879f.f14871g.d();
        c2Var.f14894x.invoke(Integer.valueOf(c2Var.f14879f.f14868d.size() + c2Var.f14879f.f14867c.size()));
    }
}
