package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public class o0 extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f7103d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f7104e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Fragment f7105f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p2 f7106g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ c4.h f7107h;

    public o0(ViewGroup viewGroup, View view, Fragment fragment, p2 p2Var, c4.h hVar) {
        this.f7103d = viewGroup;
        this.f7104e = view;
        this.f7105f = fragment;
        this.f7106g = p2Var;
        this.f7107h = hVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        boolean z16;
        ViewGroup viewGroup = this.f7103d;
        View view = this.f7104e;
        viewGroup.endViewTransition(view);
        Fragment fragment = this.f7105f;
        Animator animator2 = fragment.getAnimator();
        fragment.setAnimator(null);
        if (animator2 == null || viewGroup.indexOfChild(view) >= 0) {
            return;
        }
        c4.h hVar = this.f7107h;
        d1 d1Var = (d1) this.f7106g;
        d1Var.getClass();
        synchronized (hVar) {
            z16 = hVar.f19471a;
        }
        if (z16) {
            return;
        }
        d1Var.f6977a.removeCancellationSignal(fragment, hVar);
    }
}
