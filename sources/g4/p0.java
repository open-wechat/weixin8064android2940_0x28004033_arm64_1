package g4;

import android.view.View;
import android.view.ViewTreeObserver;

/* loaded from: classes3.dex */
public final class p0 implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {

    /* renamed from: d, reason: collision with root package name */
    public final View f235935d;

    /* renamed from: e, reason: collision with root package name */
    public ViewTreeObserver f235936e;

    /* renamed from: f, reason: collision with root package name */
    public final Runnable f235937f;

    public p0(View view, Runnable runnable) {
        this.f235935d = view;
        this.f235936e = view.getViewTreeObserver();
        this.f235937f = runnable;
    }

    public static p0 a(View view, Runnable runnable) {
        if (view == null) {
            throw new NullPointerException("view == null");
        }
        if (runnable == null) {
            throw new NullPointerException("runnable == null");
        }
        p0 p0Var = new p0(view, runnable);
        view.getViewTreeObserver().addOnPreDrawListener(p0Var);
        view.addOnAttachStateChangeListener(p0Var);
        return p0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean zIsAlive = this.f235936e.isAlive();
        View view = this.f235935d;
        if (zIsAlive) {
            this.f235936e.removeOnPreDrawListener(this);
        } else {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view.removeOnAttachStateChangeListener(this);
        this.f235937f.run();
        return true;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        this.f235936e = view.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        boolean zIsAlive = this.f235936e.isAlive();
        View view2 = this.f235935d;
        if (zIsAlive) {
            this.f235936e.removeOnPreDrawListener(this);
        } else {
            view2.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        view2.removeOnAttachStateChangeListener(this);
    }
}
