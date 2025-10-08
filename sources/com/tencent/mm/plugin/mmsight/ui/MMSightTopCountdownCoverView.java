package com.tencent.mm.plugin.mmsight.ui;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.content.Context;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Looper;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AccelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;

/* loaded from: classes3.dex */
public class MMSightTopCountdownCoverView extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f140414d;

    /* renamed from: e, reason: collision with root package name */
    public final View f140415e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f140416f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f140417g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f140418h;

    /* renamed from: i, reason: collision with root package name */
    public long f140419i;

    /* renamed from: m, reason: collision with root package name */
    public long f140420m;

    /* renamed from: n, reason: collision with root package name */
    public final Runnable f140421n;

    /* renamed from: o, reason: collision with root package name */
    public final Runnable f140422o;

    /* renamed from: p, reason: collision with root package name */
    public final ObjectAnimator f140423p;

    public MMSightTopCountdownCoverView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140414d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f140421n = new t0(this);
        this.f140422o = new u0(this);
        LayoutInflater.from(getContext()).inflate(R.layout.c1u, (ViewGroup) this, true);
        this.f140415e = findViewById(R.id.bdq);
        ImageView imageView = (ImageView) findViewById(R.id.cjt);
        this.f140416f = imageView;
        this.f140417g = (TextView) findViewById(R.id.cju);
        this.f140418h = (TextView) findViewById(R.id.cjq);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f, 1.0f);
        this.f140423p = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        setBackgroundColor(Color.argb(Math.round(127.5f), 0, 0, 0));
        a();
        setVisibility(4);
    }

    public void a() {
        Context context = getContext();
        if (context instanceof Activity) {
            Rect rectM = oj.m((Activity) context);
            int paddingLeft = getPaddingLeft();
            int paddingTop = getPaddingTop();
            if (rectM != null) {
                paddingTop += rectM.top;
            }
            setPadding(paddingLeft, paddingTop, getPaddingRight(), getPaddingBottom());
        }
    }

    public void b() {
        if (this.f140420m > 0) {
            Runnable runnable = this.f140422o;
            com.tencent.mm.sdk.platformtools.q3 q3Var = this.f140414d;
            q3Var.removeCallbacks(runnable);
            q3Var.removeCallbacks(this.f140421n);
            this.f140423p.cancel();
            this.f140416f.setAlpha(1.0f);
            this.f140417g.setText(String.format(Locale.US, "%02d:%02d", 0, 0));
            this.f140420m = 0L;
            this.f140419i = 0L;
        }
        setVisibility(4);
    }

    public void c(long j16) {
        setVisibility(0);
        this.f140419i = 0L;
        long j17 = 1000 * j16;
        this.f140420m = j17;
        Runnable runnable = this.f140422o;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f140414d;
        q3Var.removeCallbacks(runnable);
        Runnable runnable2 = this.f140421n;
        q3Var.removeCallbacks(runnable2);
        View view = this.f140415e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/MMSightTopCountdownCoverView", "switchToNormalState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/MMSightTopCountdownCoverView", "switchToNormalState", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        this.f140418h.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) this.f140417g.getLayoutParams();
        layoutParams.removeRule(2);
        layoutParams.addRule(13);
        requestLayout();
        invalidate();
        this.f140423p.start();
        ((u0) runnable).run();
        q3Var.postDelayed(runnable2, Math.max(0L, j17 - 5000));
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        Runnable runnable = this.f140422o;
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f140414d;
        q3Var.removeCallbacks(runnable);
        q3Var.removeCallbacks(this.f140421n);
        this.f140423p.cancel();
    }

    public MMSightTopCountdownCoverView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140414d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.f140421n = new t0(this);
        this.f140422o = new u0(this);
        LayoutInflater.from(getContext()).inflate(R.layout.c1u, (ViewGroup) this, true);
        this.f140415e = findViewById(R.id.bdq);
        ImageView imageView = (ImageView) findViewById(R.id.cjt);
        this.f140416f = imageView;
        this.f140417g = (TextView) findViewById(R.id.cju);
        this.f140418h = (TextView) findViewById(R.id.cjq);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(imageView, "alpha", 1.0f, 0.0f, 1.0f);
        this.f140423p = objectAnimatorOfFloat;
        objectAnimatorOfFloat.setDuration(2000L);
        objectAnimatorOfFloat.setInterpolator(new AccelerateInterpolator());
        objectAnimatorOfFloat.setRepeatCount(-1);
        objectAnimatorOfFloat.setRepeatMode(1);
        setBackgroundColor(Color.argb(Math.round(127.5f), 0, 0, 0));
        a();
        setVisibility(4);
    }
}
