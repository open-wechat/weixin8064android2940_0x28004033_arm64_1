package lu2;

import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.R;

/* loaded from: classes9.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ boolean f300685d;

    /* renamed from: e */
    public final /* synthetic */ x f300686e;

    public o0(x xVar, boolean z16) {
        this.f300686e = xVar;
        this.f300685d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f300685d;
        x xVar = this.f300686e;
        Animation animationLoadAnimation = z16 ? AnimationUtils.loadAnimation(xVar.f300710g, R.anim.c2) : AnimationUtils.loadAnimation(xVar.f300710g, R.anim.c3);
        xVar.f300716p.startAnimation(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new n0(this));
    }
}
