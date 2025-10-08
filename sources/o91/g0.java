package o91;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import com.tencent.mm.ui.nc;

/* loaded from: classes6.dex */
public final class g0 implements ViewTreeObserver.OnPreDrawListener {

    /* renamed from: d */
    public final /* synthetic */ View f317390d;

    /* renamed from: e */
    public final /* synthetic */ i0 f317391e;

    public g0(View view, i0 i0Var) {
        this.f317390d = view;
        this.f317391e = i0Var;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() throws Resources.NotFoundException {
        View view = this.f317390d;
        view.getViewTreeObserver().removeOnPreDrawListener(this);
        i0 i0Var = this.f317391e;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(i0Var.getContext(), nc.f196245a);
        animationLoadAnimation.setAnimationListener(new h0(i0Var));
        view.startAnimation(animationLoadAnimation);
        return true;
    }
}
