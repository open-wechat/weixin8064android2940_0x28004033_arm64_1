package jy3;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;

/* loaded from: classes4.dex */
public class i extends b {
    public i(Activity activity, View view, boolean z16) {
        super(activity, view, z16);
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f284698c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new g(this, z16));
        this.f284698c.addListener(new h(this));
        if (z16) {
            this.f284698c.setDuration(300L);
        } else {
            this.f284698c.setDuration(400L);
        }
    }
}
