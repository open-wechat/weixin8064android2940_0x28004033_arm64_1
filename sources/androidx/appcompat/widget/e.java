package androidx.appcompat.widget;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;

/* loaded from: classes12.dex */
public class e extends AnimatorListenerAdapter {

    /* renamed from: d */
    public final /* synthetic */ ActionBarOverlayLayout f5419d;

    public e(ActionBarOverlayLayout actionBarOverlayLayout) {
        this.f5419d = actionBarOverlayLayout;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5419d;
        actionBarOverlayLayout.C = null;
        actionBarOverlayLayout.f5178q = false;
    }

    @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animator) {
        ActionBarOverlayLayout actionBarOverlayLayout = this.f5419d;
        actionBarOverlayLayout.C = null;
        actionBarOverlayLayout.f5178q = false;
    }
}
