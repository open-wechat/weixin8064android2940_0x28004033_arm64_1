package jy3;

import android.animation.ValueAnimator;
import android.app.Activity;
import android.view.View;

/* loaded from: classes4.dex */
public class f extends b {

    /* renamed from: o */
    public int f284714o;

    /* renamed from: p */
    public long f284715p;

    /* renamed from: q */
    public long f284716q;

    public f(Activity activity, View view, boolean z16) {
        super(activity, view, z16);
        this.f284714o = 0;
        this.f284715p = 0L;
        this.f284716q = 0L;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(1.0f, 0.0f);
        this.f284698c = valueAnimatorOfFloat;
        valueAnimatorOfFloat.addUpdateListener(new d(this, z16));
        this.f284698c.addListener(new e(this, z16));
        this.f284698c.setDuration(400L);
    }
}
