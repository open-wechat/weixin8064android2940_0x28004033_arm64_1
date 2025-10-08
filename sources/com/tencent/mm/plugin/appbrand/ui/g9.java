package com.tencent.mm.plugin.appbrand.ui;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.view.ViewParent;

/* loaded from: classes8.dex */
public class g9 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f84508d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ViewParent f84509e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ i9 f84510f;

    public g9(i9 i9Var, int i16, ViewParent viewParent) {
        this.f84510f = i9Var;
        this.f84508d = i16;
        this.f84509e = viewParent;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        int iIntValue = ((Integer) valueAnimator.getAnimatedValue()).intValue();
        int i16 = this.f84508d;
        int iArgb = Color.argb(iIntValue, Color.red(i16), Color.green(i16), Color.blue(i16));
        i9 i9Var = this.f84510f;
        i9Var.f84559d.C.setBackgroundColor(iArgb);
        i9Var.f84559d.F(iArgb, !r2.O(), true);
        if (iIntValue == 0) {
            i9Var.f84559d.post(new f9(this));
        }
    }
}
