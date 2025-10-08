package m83;

import android.view.ViewPropertyAnimator;
import android.widget.ImageView;

/* loaded from: classes13.dex */
public final class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z f303495d;

    public r(z zVar) {
        this.f303495d = zVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        z zVar = this.f303495d;
        ImageView imageView = zVar.f303552d;
        if (imageView != null) {
            imageView.setAlpha(0.0f);
        }
        ImageView imageView2 = zVar.f303552d;
        ViewPropertyAnimator viewPropertyAnimatorAlpha = (imageView2 == null || (viewPropertyAnimatorAnimate = imageView2.animate()) == null) ? null : viewPropertyAnimatorAnimate.alpha(1.0f);
        if (viewPropertyAnimatorAlpha == null) {
            return;
        }
        viewPropertyAnimatorAlpha.setDuration(300L);
    }
}
