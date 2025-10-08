package com.tencent.mm.ui.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import android.view.animation.RotateAnimation;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import y3.b;

/* loaded from: classes12.dex */
public class MMProcessBar extends View {

    /* renamed from: d, reason: collision with root package name */
    public float f197941d;

    /* renamed from: e, reason: collision with root package name */
    public Animation f197942e;

    public MMProcessBar(Context context) {
        super(context);
        this.f197941d = 0.0f;
        this.f197942e = new RotateAnimation(0.0f, 360.0f);
    }

    public void a(float f16, float f17) {
        e();
        RotateAnimation rotateAnimation = new RotateAnimation(0.0f, 72000.0f, f16, f17);
        this.f197942e = rotateAnimation;
        rotateAnimation.setRepeatMode(-1);
        this.f197942e.setRepeatCount(-1);
        this.f197942e.setDuration(70000L);
        this.f197942e.setInterpolator(new LinearInterpolator());
        if (getVisibility() == 0) {
            d();
        }
    }

    public void b(float f16) {
        Animation animation = this.f197942e;
        if (animation != null && !animation.hasEnded()) {
            this.f197942e.cancel();
        }
        float f17 = this.f197941d + f16;
        this.f197941d = f17;
        setRotation(f17 * 360.0f);
    }

    public void c(int i16, int i17) throws Resources.NotFoundException {
        try {
            Drawable drawable = getResources().getDrawable(i16);
            drawable.setColorFilter(a3.f181960a.getResources().getColor(R.color.BW_70), PorterDuff.Mode.SRC_ATOP);
            if (i17 != 0) {
                b.h(drawable, ColorStateList.valueOf(i17));
            }
            setBackground(drawable);
        } catch (Exception unused) {
        }
    }

    public void d() {
        if (getVisibility() == 0) {
            startAnimation(this.f197942e);
        } else {
            m2.s("MicroMsg.MMProcessBar", "[startRotate] startRotate fail. this view Visibility=%s", Integer.valueOf(getVisibility()));
        }
    }

    public void e() {
        Animation animation = this.f197942e;
        if (animation != null) {
            animation.cancel();
        }
        clearAnimation();
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        d();
    }

    @Override // android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        e();
    }

    @Override // android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            a(getWidth() / 2.0f, getHeight() / 2.0f);
        }
    }

    public void setDuration(long j16) {
        this.f197942e.setDuration(j16);
    }

    public void setInterpolator(Interpolator interpolator) {
        this.f197942e.setInterpolator(interpolator);
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        super.setVisibility(i16);
        if (i16 == 0) {
            d();
        } else {
            e();
        }
    }

    public MMProcessBar(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f197941d = 0.0f;
        this.f197942e = new RotateAnimation(0.0f, 360.0f);
    }

    public MMProcessBar(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f197941d = 0.0f;
        this.f197942e = new RotateAnimation(0.0f, 360.0f);
    }
}
