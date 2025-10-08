package y62;

import android.animation.ObjectAnimator;
import android.view.animation.DecelerateInterpolator;
import android.widget.ImageView;

/* loaded from: classes3.dex */
public final class cm implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ImageView f430384d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f430385e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ float f430386f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ dm f430387g;

    public cm(ImageView imageView, float f16, float f17, dm dmVar) {
        this.f430384d = imageView;
        this.f430385e = f16;
        this.f430386f = f17;
        this.f430387g = dmVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ImageView imageView = this.f430384d;
        imageView.animate().translationXBy(this.f430385e).translationYBy(this.f430386f).scaleX(1.8f).scaleY(1.8f).rotationBy(((float) ((((float) Math.atan2(r3, r2)) * 180) / 3.141592653589793d)) + 90).setInterpolator(new DecelerateInterpolator()).setListener(new bm(this.f430387g, imageView)).setDuration(500L).start();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f);
        objectAnimatorOfFloat.setDuration(400L);
        objectAnimatorOfFloat.setStartDelay(100L);
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
    }
}
