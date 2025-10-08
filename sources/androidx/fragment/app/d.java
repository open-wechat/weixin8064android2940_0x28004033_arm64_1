package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes12.dex */
public class d extends AnimatorListenerAdapter {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ViewGroup f6949d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f6950e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f6951f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ m3 f6952g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ m f6953h;

    public d(p pVar, ViewGroup viewGroup, View view, boolean z16, m3 m3Var, m mVar) {
        this.f6949d = viewGroup;
        this.f6950e = view;
        this.f6951f = z16;
        this.f6952g = m3Var;
        this.f6953h = mVar;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ViewGroup viewGroup = this.f6949d;
        View view = this.f6950e;
        viewGroup.endViewTransition(view);
        if (this.f6951f) {
            this.f6952g.f7075a.a(view);
        }
        this.f6953h.a();
    }
}
