package vn2;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.finder.view.crit.LiveCritBuffAnimView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class c implements Animator.AnimatorListener {

    /* renamed from: d */
    public final /* synthetic */ LiveCritBuffAnimView f385019d;

    /* renamed from: e */
    public final /* synthetic */ View f385020e;

    public c(LiveCritBuffAnimView liveCritBuffAnimView, View view) {
        this.f385019d = liveCritBuffAnimView;
        this.f385020e = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        int i16 = LiveCritBuffAnimView.f123955g;
        this.f385019d.getClass();
        View view = this.f385020e;
        ViewParent parent = view.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(view);
        }
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator p06) {
        kotlin.jvm.internal.o.g(p06, "p0");
        String str = this.f385019d.f123957e;
        StringBuilder sb6 = new StringBuilder("[moveAndDismiss] view = ");
        View view = this.f385020e;
        sb6.append(view);
        m2.j(str, sb6.toString(), null);
        view.setTag(Boolean.TRUE);
    }
}
