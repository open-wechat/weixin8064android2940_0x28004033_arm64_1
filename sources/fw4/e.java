package fw4;

import android.content.Context;
import android.content.res.Resources;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes10.dex */
public abstract class e {
    public static Animation a(Context context) throws Resources.NotFoundException {
        if (context == null) {
            m2.e("MicroMsg.MMAnimationEffectLoader", "hy: context is null.", null);
            return null;
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(context, R.anim.f34572o);
        animationLoadAnimation.setInterpolator(new lw4.i());
        return animationLoadAnimation;
    }
}
