package com.tencent.mm.plugin.appbrand.page;

import android.content.res.Resources;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfig;

/* loaded from: classes8.dex */
public class j5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ k5 f81685d;

    public j5(k5 k5Var) {
        this.f81685d = k5Var;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException {
        k5 k5Var = this.f81685d;
        l5 l5Var = k5Var.f81713e;
        w1 w1Var = l5Var.L;
        l5Var.L = new w1(k5Var.f81713e.getContext());
        h5 h5Var = new h5(this);
        k5Var.f81713e.L.setPositiveButton(h5Var);
        k5Var.f81713e.L.setNegativeButton(h5Var);
        l5 pageContainer = k5Var.f81713e;
        w1 w1Var2 = pageContainer.L;
        i5 i5Var = new i5(this, w1Var);
        w1Var2.getClass();
        kotlin.jvm.internal.o.g(pageContainer, "pageContainer");
        w1Var2.K = pageContainer;
        pageContainer.addView(w1Var2, new FrameLayout.LayoutParams(-1, -1));
        w1Var2.bringToFront();
        AppBrandRuntime runtime = pageContainer.getRuntime();
        kotlin.jvm.internal.o.d(runtime);
        rd1.b bVar = w1Var2.L;
        if (bVar != null) {
            AppBrandInitConfig appBrandInitConfigA0 = runtime.a0();
            String str = appBrandInitConfigA0 != null ? appBrandInitConfigA0.f72849e : null;
            if (str == null) {
                str = "";
            }
            bVar.setMainTitle(str);
            bVar.setBackgroundColor(0);
            bVar.setForegroundStyle(true);
            bVar.l(true, rd1.h0.PageConfig);
        }
        ImageView imageView = w1Var2.M;
        if (imageView != null) {
            ColorMatrix colorMatrix = new ColorMatrix();
            colorMatrix.setSaturation(0.0f);
            imageView.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
            wt0.b bVar2 = wt0.d0.f417016a;
            AppBrandInitConfig appBrandInitConfigA02 = runtime.a0();
            bVar2.b(imageView, appBrandInitConfigA02 != null ? appBrandInitConfigA02.f72850f : null, wt0.a.h(), wt0.q0.f417042d);
        }
        Animation animation = w1Var2.f82087J;
        if (animation != null) {
            animation.cancel();
        }
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(w1Var2.getContext(), com.tencent.mm.ui.nc.f196245a);
        w1Var2.f82087J = animationLoadAnimation;
        kotlin.jvm.internal.o.d(animationLoadAnimation);
        animationLoadAnimation.setAnimationListener(new v1(w1Var2, i5Var));
        Animation animation2 = w1Var2.f82087J;
        kotlin.jvm.internal.o.d(animation2);
        w1Var2.startAnimation(animation2);
    }
}
