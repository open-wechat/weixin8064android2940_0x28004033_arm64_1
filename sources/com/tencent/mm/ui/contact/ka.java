package com.tencent.mm.ui.contact;

import android.app.Activity;
import android.view.animation.AlphaAnimation;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class ka {

    /* renamed from: a, reason: collision with root package name */
    public TextView f194059a;

    /* renamed from: b, reason: collision with root package name */
    public AlphaAnimation f194060b;

    /* renamed from: c, reason: collision with root package name */
    public AlphaAnimation f194061c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f194062d = false;

    public void a(Activity activity, int i16, int i17) {
        if (i17 <= 0 || i16 != i17 + 1 || this.f194062d) {
            if (i16 < i17) {
                b(activity);
                this.f194062d = false;
                return;
            }
            return;
        }
        if (this.f194059a == null) {
            this.f194059a = (TextView) activity.findViewById(R.id.mij);
        }
        if (this.f194059a.getVisibility() == 0) {
            return;
        }
        this.f194059a.setText(R.string.i3o);
        this.f194059a.setOnClickListener(new ia(this, activity));
        if (this.f194060b == null) {
            this.f194060b = new AlphaAnimation(0.0f, 1.0f);
        }
        this.f194060b.setDuration(300L);
        AlphaAnimation alphaAnimation = this.f194061c;
        if (alphaAnimation != null) {
            alphaAnimation.cancel();
        }
        this.f194059a.setVisibility(0);
        this.f194059a.startAnimation(this.f194060b);
    }

    public final void b(Activity activity) {
        if (this.f194059a == null) {
            this.f194059a = (TextView) activity.findViewById(R.id.mij);
        }
        if (this.f194059a.getVisibility() == 8) {
            return;
        }
        if (this.f194061c == null) {
            AlphaAnimation alphaAnimation = new AlphaAnimation(1.0f, 0.0f);
            this.f194061c = alphaAnimation;
            alphaAnimation.setAnimationListener(new ja(this));
        }
        this.f194061c.setDuration(300L);
        AlphaAnimation alphaAnimation2 = this.f194060b;
        if (alphaAnimation2 != null) {
            alphaAnimation2.cancel();
        }
        this.f194059a.startAnimation(this.f194061c);
    }
}
