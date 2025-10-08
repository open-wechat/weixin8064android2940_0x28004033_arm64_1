package ro2;

import android.animation.Animator;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.tencent.mm.plugin.finder.view.whatnews.FinderWhatsNewView;
import kotlin.jvm.internal.o;

/* loaded from: classes3.dex */
public final class d implements Animator.AnimatorListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderWhatsNewView f347635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f347636e;

    public d(FinderWhatsNewView finderWhatsNewView, View view) {
        this.f347635d = finderWhatsNewView;
        this.f347636e = view;
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationCancel(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationEnd(Animator animation) {
        o.g(animation, "animation");
        FinderWhatsNewView finderWhatsNewView = this.f347635d;
        ViewParent parent = finderWhatsNewView.getParent();
        o.e(parent, "null cannot be cast to non-null type android.view.ViewGroup");
        ((ViewGroup) parent).removeView(this.f347636e);
        finderWhatsNewView.getDetachFinish().invoke();
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationRepeat(Animator animation) {
        o.g(animation, "animation");
    }

    @Override // android.animation.Animator.AnimatorListener
    public void onAnimationStart(Animator animation) {
        o.g(animation, "animation");
    }
}
