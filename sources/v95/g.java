package v95;

import android.animation.ObjectAnimator;
import android.content.res.Resources;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import com.tencent.mm.R;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;

/* loaded from: classes10.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f380497d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WcPayKeyboard f380498e;

    public g(WcPayKeyboard wcPayKeyboard, boolean z16) {
        this.f380498e = wcPayKeyboard;
        this.f380497d = z16;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        WcPayKeyboard wcPayKeyboard = this.f380498e;
        if (wcPayKeyboard.C) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(wcPayKeyboard.getContext(), R.anim.f34723e0);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            animationLoadAnimation.setDuration(330L);
            animationLoadAnimation.setAnimationListener(new j(wcPayKeyboard, this.f380497d));
            wcPayKeyboard.f200462w.startAnimation(animationLoadAnimation);
            return;
        }
        int height = wcPayKeyboard.f200462w.getHeight();
        if (wcPayKeyboard.F == null) {
            float translationY = wcPayKeyboard.f200462w.getTranslationY();
            wcPayKeyboard.F = ObjectAnimator.ofFloat(wcPayKeyboard.f200462w, "translationY", height + translationY, translationY);
            wcPayKeyboard.F.setDuration(300L);
            wcPayKeyboard.F.setInterpolator(new AccelerateDecelerateInterpolator());
        }
        wcPayKeyboard.F.removeAllListeners();
        wcPayKeyboard.F.addListener(new e(this));
        wcPayKeyboard.F.removeAllUpdateListeners();
        wcPayKeyboard.F.addUpdateListener(new f(this, height));
        wcPayKeyboard.F.start();
        if (wcPayKeyboard.H != null) {
            float f16 = height;
            vm4.j jVar = ((gf4.f) wcPayKeyboard.H).f238059a;
            if (jVar != null) {
                jVar.a(f16);
            }
        }
    }
}
