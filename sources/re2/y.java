package re2;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes3.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f344625d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f344626e;

    public y(Bitmap bitmap, c0 c0Var) {
        this.f344625d = bitmap;
        this.f344626e = c0Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        c0 c0Var = this.f344626e;
        Bitmap bitmap = this.f344625d;
        if (bitmap == null) {
            m2.e(c0Var.f344568m, "load product img failed", null);
            ImageView imageViewY = c0Var.y();
            if (imageViewY == null) {
                return;
            }
            imageViewY.setVisibility(8);
            return;
        }
        ImageView imageViewY2 = c0Var.y();
        if (imageViewY2 != null) {
            imageViewY2.setVisibility(0);
        }
        ImageView imageViewY3 = c0Var.y();
        if (imageViewY3 != null) {
            imageViewY3.setImageBitmap(bitmap);
        }
        Animator animator = c0Var.f344573r;
        if (animator != null) {
            animator.cancel();
        }
        TextView textViewX = c0Var.x();
        if (textViewX != null) {
            textViewX.setVisibility(8);
        }
        View viewQ = c0Var.q();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(viewQ, "scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(viewQ, "scaleY", 0.0f, 1.0f);
        AnimatorSet animatorSet = new AnimatorSet();
        animatorSet.setDuration(500L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        animatorSet.addListener(new x(c0Var));
        animatorSet.start();
        c0Var.f344573r = animatorSet;
    }
}
