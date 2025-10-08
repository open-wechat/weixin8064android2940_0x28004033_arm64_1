package m83;

import android.view.View;
import android.view.ViewPropertyAnimator;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes3.dex */
public final class f implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ g f303416d;

    public f(g gVar) {
        this.f303416d = gVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction;
        g gVar = this.f303416d;
        if (gVar.f303430h) {
            return;
        }
        View view = gVar.f303425c;
        if (view != null) {
            view.clearAnimation();
        }
        WeImageView weImageView = gVar.f303424b;
        if (weImageView != null) {
            weImageView.setVisibility(0);
        }
        View view2 = gVar.f303425c;
        if (view2 == null || (viewPropertyAnimatorAnimate = view2.animate()) == null || (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) == null || (duration = viewPropertyAnimatorAlpha.setDuration(100L)) == null || (viewPropertyAnimatorWithStartAction = duration.withStartAction(new e(gVar))) == null) {
            return;
        }
        viewPropertyAnimatorWithStartAction.start();
    }
}
