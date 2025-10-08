package l0;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes12.dex */
public class m0 implements View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n0 f294913d;

    public m0(n0 n0Var) {
        this.f294913d = n0Var;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        n0 n0Var = this.f294913d;
        ViewTreeObserver viewTreeObserver = n0Var.f294934v;
        if (viewTreeObserver != null) {
            if (!viewTreeObserver.isAlive()) {
                n0Var.f294934v = view.getViewTreeObserver();
            }
            n0Var.f294934v.removeGlobalOnLayoutListener(n0Var.f294928p);
        }
        view.removeOnAttachStateChangeListener(this);
    }
}
