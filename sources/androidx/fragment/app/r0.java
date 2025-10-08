package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorInflater;
import android.content.Context;
import android.content.res.Resources;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public abstract class r0 {
    public static p0 a(Context context, Fragment fragment, boolean z16, boolean z17) {
        int nextTransition = fragment.getNextTransition();
        int popEnterAnim = z17 ? z16 ? fragment.getPopEnterAnim() : fragment.getPopExitAnim() : z16 ? fragment.getEnterAnim() : fragment.getExitAnim();
        boolean z18 = false;
        fragment.setAnimations(0, 0, 0, 0);
        ViewGroup viewGroup = fragment.mContainer;
        if (viewGroup != null && viewGroup.getTag(R.id.p3q) != null) {
            fragment.mContainer.setTag(R.id.p3q, null);
        }
        ViewGroup viewGroup2 = fragment.mContainer;
        if (viewGroup2 != null && viewGroup2.getLayoutTransition() != null) {
            return null;
        }
        Animation animationOnCreateAnimation = fragment.onCreateAnimation(nextTransition, z16, popEnterAnim);
        if (animationOnCreateAnimation != null) {
            return new p0(animationOnCreateAnimation);
        }
        Animator animatorOnCreateAnimator = fragment.onCreateAnimator(nextTransition, z16, popEnterAnim);
        if (animatorOnCreateAnimator != null) {
            return new p0(animatorOnCreateAnimator);
        }
        if (popEnterAnim == 0 && nextTransition != 0) {
            popEnterAnim = nextTransition != 4097 ? nextTransition != 4099 ? nextTransition != 8194 ? -1 : z16 ? R.animator.f34809g : R.animator.f34810h : z16 ? R.animator.f34811i : R.animator.f34812j : z16 ? R.animator.f34813k : R.animator.f34814l;
        }
        if (popEnterAnim != 0) {
            boolean zEquals = "anim".equals(context.getResources().getResourceTypeName(popEnterAnim));
            if (zEquals) {
                try {
                    Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, popEnterAnim);
                    if (animationLoadAnimation != null) {
                        return new p0(animationLoadAnimation);
                    }
                    z18 = true;
                } catch (Resources.NotFoundException e16) {
                    throw e16;
                } catch (RuntimeException unused) {
                }
            }
            if (!z18) {
                try {
                    Animator animatorLoadAnimator = AnimatorInflater.loadAnimator(context, popEnterAnim);
                    if (animatorLoadAnimator != null) {
                        return new p0(animatorLoadAnimator);
                    }
                } catch (RuntimeException e17) {
                    if (zEquals) {
                        throw e17;
                    }
                    Animation animationLoadAnimation2 = AnimationUtils.loadAnimation(context, popEnterAnim);
                    if (animationLoadAnimation2 != null) {
                        return new p0(animationLoadAnimation2);
                    }
                }
            }
        }
        return null;
    }
}
