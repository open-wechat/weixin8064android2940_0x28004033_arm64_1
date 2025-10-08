package com.tencent.mm.plugin.sns.ad.widget.living;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public class LivingDescBarLayout extends RelativeLayout implements r75.a0 {

    /* renamed from: d, reason: collision with root package name */
    public ImageView f153877d;

    /* renamed from: e, reason: collision with root package name */
    public f0 f153878e;

    /* renamed from: f, reason: collision with root package name */
    public g0 f153879f;

    public LivingDescBarLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f153879f = null;
    }

    public boolean a() {
        SnsMethodCalculate.markStartTimeMs("isAdapterEmpty", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        f0 f0Var = this.f153878e;
        if (f0Var == null) {
            SnsMethodCalculate.markEndTimeMs("isAdapterEmpty", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
            return false;
        }
        SnsMethodCalculate.markStartTimeMs("isAdapterEmpty", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout$AlternatelySlideController");
        g0 g0Var = f0Var.f153928h;
        boolean z16 = g0Var == null || g0Var.getCount() <= 0;
        SnsMethodCalculate.markEndTimeMs("isAdapterEmpty", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout$AlternatelySlideController");
        SnsMethodCalculate.markEndTimeMs("isAdapterEmpty", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        return z16;
    }

    public void b() {
        SnsMethodCalculate.markStartTimeMs("notifyCurrentDataChange", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        f0 f0Var = this.f153878e;
        if (f0Var != null) {
            SnsMethodCalculate.markStartTimeMs("notifyCurrentDataChange", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout$AlternatelySlideController");
            try {
                g0 g0Var = f0Var.f153928h;
                if (g0Var != null && g0Var.getCount() > 0 && f0Var.a()) {
                    m2.j("SlideController", "notifyCurrentDataChange, mCurrentVisibleView pre text is " + ((Object) f0Var.f153924d.getText()) + ", mToVisibleView pre text is " + ((Object) f0Var.f153925e.getText()), null);
                    String strB = f0Var.f153928h.b(f0Var.f153929i);
                    f0Var.f153924d.setText(strB);
                    String strB2 = f0Var.f153928h.b((f0Var.f153929i + 1) % f0Var.f153928h.getCount());
                    f0Var.f153925e.setText(strB2);
                    m2.j("SlideController", "notifyCurrentDataChange, mCurrentVisibleView: " + strB + ", mToVisibleView: " + strB2, null);
                }
            } catch (Throwable th6) {
                m2.e("SlideController", th6.toString(), null);
            }
            SnsMethodCalculate.markEndTimeMs("notifyCurrentDataChange", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout$AlternatelySlideController");
        }
        SnsMethodCalculate.markEndTimeMs("notifyCurrentDataChange", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
    }

    public void c() {
        SnsMethodCalculate.markStartTimeMs("stopSlide", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        f0 f0Var = this.f153878e;
        if (f0Var != null) {
            f0Var.e();
        }
        SnsMethodCalculate.markEndTimeMs("stopSlide", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        SnsMethodCalculate.markStartTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        super.onAttachedToWindow();
        m2.s("SnsAd.LivingDescBarLayout", "onAttachedToWindow is called!!", null);
        f0 f0Var = this.f153878e;
        g0 g0Var = this.f153879f;
        if (f0Var != null && g0Var != null) {
            m2.j("SnsAd.LivingDescBarLayout", "the LivingDescBarLayout attached to window, and record adapter is not null, set adapter", null);
            f0Var.c(g0Var);
        }
        this.f153879f = null;
        SnsMethodCalculate.markEndTimeMs("onAttachedToWindow", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        SnsMethodCalculate.markStartTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        super.onDetachedFromWindow();
        f0 f0Var = this.f153878e;
        if (f0Var != null) {
            f0Var.c(null);
        }
        SnsMethodCalculate.markEndTimeMs("onDetachedFromWindow", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        SnsMethodCalculate.markStartTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        super.onFinishInflate();
        try {
            ImageView imageView = (ImageView) findViewById(R.id.f39391ka);
            this.f153877d = imageView;
            imageView.setImageResource(R.raw.ad_living_description_icon);
            this.f153878e = new f0((TextView) findViewById(R.id.f39389k8), (TextView) findViewById(R.id.f39390k9));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("onFinishInflate", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
    }

    public void setIconImage(Drawable drawable) {
        SnsMethodCalculate.markStartTimeMs("setIconImage", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        ImageView imageView = this.f153877d;
        if (imageView != null && drawable != null) {
            imageView.setImageDrawable(drawable);
        }
        SnsMethodCalculate.markEndTimeMs("setIconImage", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
    }

    public void setSlideAdapter(g0 g0Var) {
        SnsMethodCalculate.markStartTimeMs("setSlideAdapter", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
        f0 f0Var = this.f153878e;
        if (f0Var != null) {
            if (isAttachedToWindow()) {
                m2.j("SnsAd.LivingDescBarLayout", "the LivingDescBarLayout has attach to window, set adapter", null);
                f0Var.c(g0Var);
            } else {
                m2.s("SnsAd.LivingDescBarLayout", "the LivingDescBarLayout has not attach to window, record adapter", null);
                this.f153879f = g0Var;
            }
        }
        SnsMethodCalculate.markEndTimeMs("setSlideAdapter", "com.tencent.mm.plugin.sns.ad.widget.living.LivingDescBarLayout");
    }

    public LivingDescBarLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f153879f = null;
    }
}
