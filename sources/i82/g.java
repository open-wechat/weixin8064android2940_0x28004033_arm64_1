package i82;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.PointF;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.animation.PathInterpolator;
import android.widget.ImageView;
import kotlin.jvm.internal.l0;
import kotlin.jvm.internal.o;
import ph5.c0;

/* loaded from: classes3.dex */
public final class g {

    /* renamed from: b, reason: collision with root package name */
    public static final PathInterpolator f268289b = new PathInterpolator(0.25f, 0.1f, 0.25f, 1.0f);

    /* renamed from: a, reason: collision with root package name */
    public final ViewGroup f268290a;

    public g(ViewGroup rootView) {
        o.g(rootView, "rootView");
        this.f268290a = rootView;
    }

    public static final void a(g gVar, ImageView imageView, long j16, ObjectAnimator... objectAnimatorArr) {
        gVar.getClass();
        AnimatorSet animatorSet = new AnimatorSet();
        l0 l0Var = new l0(2);
        l0Var.b(objectAnimatorArr);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_X, 0.0f, 1.0f);
        objectAnimatorOfFloat.setDuration(gVar.c(j16, 500L));
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.SCALE_Y, 0.0f, 1.0f);
        objectAnimatorOfFloat2.setDuration(gVar.c(j16, 500L));
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, 0.0f, 20.0f);
        objectAnimatorOfFloat3.setStartDelay(0L);
        objectAnimatorOfFloat3.setDuration(gVar.c(j16, 500L));
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ROTATION, 20.0f, 45.0f);
        objectAnimatorOfFloat4.setStartDelay(gVar.c(j16, 1150L));
        objectAnimatorOfFloat4.setDuration(gVar.c(j16, 500L));
        ObjectAnimator objectAnimatorOfFloat5 = ObjectAnimator.ofFloat(imageView, (Property<ImageView, Float>) View.ALPHA, 1.0f, 0.0f);
        objectAnimatorOfFloat5.setStartDelay(gVar.c(j16, 1150L));
        objectAnimatorOfFloat5.setDuration(gVar.c(j16, 500L));
        l0Var.b(c0.i(objectAnimatorOfFloat, objectAnimatorOfFloat2, objectAnimatorOfFloat3, objectAnimatorOfFloat4, objectAnimatorOfFloat5).toArray(new Animator[0]));
        animatorSet.playTogether((Animator[]) l0Var.d(new Animator[l0Var.c()]));
        animatorSet.start();
        animatorSet.addListener(new d(gVar, imageView));
    }

    public final void b(ImageView imageView, PointF pointF, di5.a aVar) {
        imageView.setVisibility(4);
        ViewParent parent = imageView.getParent();
        ViewGroup viewGroup = this.f268290a;
        if (!o.b(parent, viewGroup)) {
            viewGroup.addView(imageView, 0);
        }
        imageView.post(new c(imageView, pointF, aVar));
    }

    public final long c(long j16, long j17) {
        return (j16 * 500) / 1650;
    }

    public final void d(ImageView imageView, PointF start, PointF end, long j16) {
        o.g(imageView, "imageView");
        o.g(start, "start");
        o.g(end, "end");
        b(imageView, start, new f(imageView, start, end, this, j16));
    }
}
