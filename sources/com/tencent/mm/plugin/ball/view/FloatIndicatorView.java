package com.tencent.mm.plugin.ball.view;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Vibrator;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.ball.ui.r0;
import com.tencent.mm.plugin.ball.ui.u0;
import com.tencent.mm.sdk.platformtools.m2;
import ji1.c0;
import ki1.n1;
import u3.f;
import u3.j;

/* loaded from: classes13.dex */
public class FloatIndicatorView extends FrameLayout {

    /* renamed from: d */
    public ImageView f88159d;

    /* renamed from: e */
    public TextView f88160e;

    /* renamed from: f */
    public Vibrator f88161f;

    /* renamed from: g */
    public Animator f88162g;

    /* renamed from: h */
    public Animator f88163h;

    /* renamed from: i */
    public n1 f88164i;

    /* renamed from: m */
    public boolean f88165m;

    public FloatIndicatorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public void a(int i16, boolean z16) {
        if (z16 || i16 < 5) {
            m2.j("MicroMsg.FloatIndicatorView", "onFloatBallInfoCountChanged, float ball not full, count:%s", Integer.valueOf(i16));
            this.f88165m = false;
            this.f88160e.setText(R.string.c0v);
            TextView textView = this.f88160e;
            Context context = getContext();
            Object obj = j.f369215a;
            textView.setTextColor(f.a(context, R.color.qr));
            this.f88159d.setImageResource(R.drawable.en);
            return;
        }
        m2.j("MicroMsg.FloatIndicatorView", "onFloatBallInfoCountChanged, float ball full, count:%s", Integer.valueOf(i16));
        this.f88165m = true;
        this.f88160e.setText(R.string.fap);
        TextView textView2 = this.f88160e;
        Context context2 = getContext();
        Object obj2 = j.f369215a;
        textView2.setTextColor(f.a(context2, R.color.qq));
        this.f88159d.setImageResource(R.drawable.em);
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        n1 n1Var = this.f88164i;
        if (n1Var == null || configuration == null) {
            return;
        }
        boolean z16 = configuration.orientation == 2;
        m2.j("MicroMsg.FloatIndicatorController", "onOrientationChanged, isLandscape:%s", Boolean.valueOf(z16));
        u0 u0Var = ((r0) n1Var).f87935a;
        u0Var.getClass();
        m2.j("MicroMsg.FloatIndicatorController", "updateOrientation, isLandscape:%b", Boolean.valueOf(z16));
        u0Var.f87947g = z16;
        u0Var.d();
        FrameLayout.LayoutParams layoutParams = u0Var.f87946f;
        layoutParams.bottomMargin = u0Var.f87945e;
        layoutParams.rightMargin = u0Var.f87944d;
        u0Var.f87943c.setLayoutParams(layoutParams);
        m2.j("MicroMsg.FloatIndicatorController", "onOrientationChanged layoutParams, right:%s, bottom:%s", Integer.valueOf(u0Var.f87946f.rightMargin), Integer.valueOf(u0Var.f87946f.bottomMargin));
    }

    public void setOnOrientationChangedListener(n1 n1Var) {
        this.f88164i = n1Var;
    }

    public FloatIndicatorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        View.inflate(context, R.layout.bo8, this);
        this.f88159d = (ImageView) findViewById(R.id.aaj);
        this.f88160e = (TextView) findViewById(R.id.hc9);
        this.f88161f = (Vibrator) context.getSystemService("vibrator");
        float f16 = c0.f280167s;
        AnimatorSet animatorSet = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f88159d, "scaleX", f16, 1.0f);
        objectAnimatorOfFloat.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat2 = ObjectAnimator.ofFloat(this.f88159d, "scaleY", f16, 1.0f);
        objectAnimatorOfFloat2.setDuration(200L);
        animatorSet.playTogether(objectAnimatorOfFloat, objectAnimatorOfFloat2);
        this.f88162g = animatorSet;
        AnimatorSet animatorSet2 = new AnimatorSet();
        ObjectAnimator objectAnimatorOfFloat3 = ObjectAnimator.ofFloat(this.f88159d, "scaleX", 1.0f, f16);
        objectAnimatorOfFloat3.setDuration(200L);
        ObjectAnimator objectAnimatorOfFloat4 = ObjectAnimator.ofFloat(this.f88159d, "scaleY", 1.0f, f16);
        objectAnimatorOfFloat4.setDuration(200L);
        animatorSet2.playTogether(objectAnimatorOfFloat3, objectAnimatorOfFloat4);
        this.f88163h = animatorSet2;
    }
}
