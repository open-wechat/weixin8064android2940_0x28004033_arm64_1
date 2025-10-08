package com.tencent.mm.view;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;
import android.widget.FrameLayout;
import s65.j6;
import s65.k6;
import s65.m6;

/* loaded from: classes3.dex */
public class AnimationLayout extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final RectF f199981d;

    /* renamed from: e, reason: collision with root package name */
    public final Rect f199982e;

    public AnimationLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f199981d = new RectF();
        this.f199982e = new Rect();
    }

    public void a(View view, View view2, ViewAnimHelper$ViewInfo viewAnimHelper$ViewInfo, Animator.AnimatorListener animatorListener, ValueAnimator.AnimatorUpdateListener animatorUpdateListener) {
        Rect rect = m6.b(this, view2).f200172d;
        float fWidth = (rect.width() * 1.0f) / viewAnimHelper$ViewInfo.f200172d.width();
        Rect rect2 = viewAnimHelper$ViewInfo.f200172d;
        float fHeight = (rect.height() * 1.0f) / rect2.height();
        s65.d dVar = new s65.d(this, fWidth > fHeight ? fWidth : 1.0f, fHeight > fWidth ? fHeight : 1.0f, fHeight, fWidth, animatorUpdateListener);
        Rect rect3 = m6.b(this, null).f200172d;
        float fMax = Math.max((rect2.height() * 1.0f) / rect3.height(), (rect2.width() * 1.0f) / rect3.width());
        float scaleX = getScaleX();
        float translationX = getTranslationX();
        float scaleY = getScaleY();
        float translationY = getTranslationY();
        float alpha = view.getAlpha();
        float fCenterX = rect3.centerX();
        float fCenterY = rect3.centerY();
        float fCenterX2 = rect2.centerX();
        float fCenterY2 = rect2.centerY();
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        valueAnimatorOfFloat.setInterpolator(new DecelerateInterpolator(1.2f));
        valueAnimatorOfFloat.addUpdateListener(new j6(this, translationX, fCenterX2, fCenterX, translationY, fCenterY2, fCenterY, scaleX, fMax, scaleY, view, alpha, dVar));
        valueAnimatorOfFloat.addListener(new k6(animatorListener));
        valueAnimatorOfFloat.setInterpolator(new LinearInterpolator());
        valueAnimatorOfFloat.setDuration(240L);
        valueAnimatorOfFloat.start();
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        Rect rect = this.f199982e;
        if (rect.isEmpty()) {
            canvas.getClipBounds(rect);
        }
        RectF rectF = this.f199981d;
        if (rectF.isEmpty()) {
            super.draw(canvas);
            return;
        }
        canvas.save();
        canvas.clipRect(rectF);
        super.draw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (getBackground() == null) {
            setBackgroundColor(0);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f199981d.setEmpty();
    }

    public AnimationLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f199981d = new RectF();
        this.f199982e = new Rect();
    }
}
