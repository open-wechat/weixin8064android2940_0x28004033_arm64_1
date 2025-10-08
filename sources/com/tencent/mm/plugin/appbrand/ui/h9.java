package com.tencent.mm.plugin.appbrand.ui;

import android.animation.ValueAnimator;
import android.graphics.Color;
import android.widget.TextView;

/* loaded from: classes8.dex */
public class h9 implements ValueAnimator.AnimatorUpdateListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f84539d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ i9 f84540e;

    public h9(i9 i9Var, int i16) {
        this.f84540e = i9Var;
        this.f84539d = i16;
    }

    @Override // android.animation.ValueAnimator.AnimatorUpdateListener
    public void onAnimationUpdate(ValueAnimator valueAnimator) {
        float fFloatValue = ((Float) valueAnimator.getAnimatedValue()).floatValue();
        i9 i9Var = this.f84540e;
        TextView textView = i9Var.f84559d.A;
        int iRound = Math.round(255.0f * fFloatValue);
        int i16 = this.f84539d;
        textView.setTextColor(Color.argb(iRound, Color.red(i16), Color.green(i16), Color.blue(i16)));
        i9Var.f84559d.B.setAlpha(fFloatValue);
        i9Var.f84559d.f84348z.setAlpha(fFloatValue);
        i9Var.f84559d.H.setAlpha(fFloatValue);
        b9 b9Var = i9Var.f84559d;
        b9Var.F(b9Var.getBgColor(), !i9Var.f84559d.O(), true);
    }
}
