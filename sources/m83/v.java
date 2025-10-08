package m83;

import android.graphics.Bitmap;
import android.view.ViewPropertyAnimator;
import android.widget.ImageView;

/* loaded from: classes13.dex */
public final class v implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ z f303508d;

    /* renamed from: e */
    public final /* synthetic */ Bitmap f303509e;

    /* renamed from: f */
    public final /* synthetic */ int f303510f;

    /* renamed from: g */
    public final /* synthetic */ int f303511g;

    /* renamed from: h */
    public final /* synthetic */ String f303512h;

    public v(z zVar, Bitmap bitmap, int i16, int i17, String str) {
        this.f303508d = zVar;
        this.f303509e = bitmap;
        this.f303510f = i16;
        this.f303511g = i17;
        this.f303512h = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ViewPropertyAnimator viewPropertyAnimatorAnimate;
        ViewPropertyAnimator viewPropertyAnimatorAlpha;
        ViewPropertyAnimator duration;
        ViewPropertyAnimator listener;
        ViewPropertyAnimator viewPropertyAnimatorWithStartAction;
        z zVar = this.f303508d;
        ImageView imageView = zVar.f303552d;
        if (imageView != null && (viewPropertyAnimatorAnimate = imageView.animate()) != null && (viewPropertyAnimatorAlpha = viewPropertyAnimatorAnimate.alpha(0.0f)) != null && (duration = viewPropertyAnimatorAlpha.setDuration(300L)) != null && (listener = duration.setListener(new t(zVar, this.f303512h))) != null && (viewPropertyAnimatorWithStartAction = listener.withStartAction(new u(zVar))) != null) {
            viewPropertyAnimatorWithStartAction.start();
        }
        zVar.e(this.f303509e, this.f303510f, this.f303511g, 1);
    }
}
