package com.tencent.mm.plugin.mmsight.ui;

import android.animation.AnimatorListenerAdapter;
import android.animation.ArgbEvaluator;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Looper;
import android.os.SystemClock;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewPropertyAnimator;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.ad;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes13.dex */
public class MMSightRecordButton extends FrameLayout {
    public static final int M = ViewConfiguration.getTapTimeout();
    public static final float N = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.a5z) / com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.a5y);
    public i0 A;
    public g0 B;
    public Drawable C;
    public Drawable D;
    public float E;
    public boolean F;
    public boolean G;
    public boolean H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f140390J;
    public final Runnable K;
    public final Runnable L;

    /* renamed from: d, reason: collision with root package name */
    public long f140391d;

    /* renamed from: e, reason: collision with root package name */
    public View f140392e;

    /* renamed from: f, reason: collision with root package name */
    public View f140393f;

    /* renamed from: g, reason: collision with root package name */
    public View f140394g;

    /* renamed from: h, reason: collision with root package name */
    public MMSightCircularProgressBar f140395h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f140396i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f140397m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f140398n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f140399o;

    /* renamed from: p, reason: collision with root package name */
    public ViewPropertyAnimator f140400p;

    /* renamed from: q, reason: collision with root package name */
    public ViewPropertyAnimator f140401q;

    /* renamed from: r, reason: collision with root package name */
    public ValueAnimator f140402r;

    /* renamed from: s, reason: collision with root package name */
    public ValueAnimator f140403s;

    /* renamed from: t, reason: collision with root package name */
    public ViewPropertyAnimator f140404t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f140405u;

    /* renamed from: v, reason: collision with root package name */
    public int f140406v;

    /* renamed from: w, reason: collision with root package name */
    public final int f140407w;

    /* renamed from: x, reason: collision with root package name */
    public final int f140408x;

    /* renamed from: y, reason: collision with root package name */
    public j0 f140409y;

    /* renamed from: z, reason: collision with root package name */
    public h0 f140410z;

    public MMSightRecordButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f140391d = -1L;
        this.f140396i = false;
        this.f140397m = false;
        this.f140398n = false;
        this.f140399o = false;
        this.f140405u = false;
        this.f140407w = -1;
        this.f140408x = -2130706433;
        this.E = -1.0f;
        this.F = true;
        this.G = false;
        this.H = false;
        this.I = false;
        this.f140390J = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.K = new d0(this);
        this.L = new e0(this);
        e();
    }

    public static void a(MMSightRecordButton mMSightRecordButton) {
        if (mMSightRecordButton.I) {
            if (mMSightRecordButton.f140396i) {
                mMSightRecordButton.f140396i = false;
                mMSightRecordButton.f140410z.c();
                return;
            }
            mMSightRecordButton.f140396i = true;
            mMSightRecordButton.j(null);
            mMSightRecordButton.f140398n = true;
            h0 h0Var = mMSightRecordButton.f140410z;
            if (h0Var != null) {
                h0Var.a();
            }
        }
    }

    public void c() {
        if (!this.I) {
            this.f140395h.a();
            this.f140395h.setVisibility(8);
            return;
        }
        MMSightCircularProgressBar mMSightCircularProgressBar = this.f140395h;
        e2 e2Var = mMSightCircularProgressBar.f140386w;
        if (e2Var != null) {
            e2Var.f140522g = false;
            e2Var.f140519d = 0L;
            mMSightCircularProgressBar.f140386w = null;
        }
        if (mMSightCircularProgressBar.f140380q > 0.0f) {
            ArrayList arrayList = mMSightCircularProgressBar.f140388y;
            if ((arrayList.size() > 0 && mMSightCircularProgressBar.f140380q > ((Float) arrayList.get(arrayList.size() - 1)).floatValue()) || arrayList.size() == 0) {
                arrayList.add(Float.valueOf(mMSightCircularProgressBar.f140380q));
            }
        }
        mMSightCircularProgressBar.invalidate();
    }

    public void d() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "hideProgressBar", null);
        View view = this.f140394g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/MMSightRecordButton", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/MMSightRecordButton", "hideProgressBar", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void e() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "init, longPressTimeout: %s, tapTimeout: %s", 500, Integer.valueOf(M));
        this.C = getContext().getResources().getDrawable(R.drawable.apc);
        this.D = getContext().getResources().getDrawable(R.drawable.apd);
        ad.b(getContext()).inflate(R.layout.c1w, (ViewGroup) this, true);
        this.f140392e = findViewById(R.id.f41791hd2);
        this.f140393f = findViewById(R.id.kn_);
        this.f140394g = findViewById(R.id.lbl);
        this.f140395h = (MMSightCircularProgressBar) findViewById(R.id.bwr);
        this.f140392e.setBackgroundDrawable(this.C);
        this.f140393f.setBackgroundDrawable(this.D);
        this.F = true;
    }

    public void f() {
        setClipChildren(false);
        this.F = true;
        this.f140392e.setScaleX(1.0f);
        this.f140392e.setScaleY(1.0f);
        this.f140393f.setScaleX(1.0f);
        this.f140393f.setScaleY(1.0f);
        View view = this.f140394g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/MMSightRecordButton", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/MMSightRecordButton", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        c();
        this.f140395h.a();
    }

    public final void g(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f140399o = true;
        ViewPropertyAnimator viewPropertyAnimator = this.f140404t;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            this.f140404t = null;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleY = this.f140392e.animate().scaleX(1.0f).scaleY(1.0f);
        this.f140404t = viewPropertyAnimatorScaleY;
        viewPropertyAnimatorScaleY.setListener(new b0(this, animatorListenerAdapter)).setDuration(150L).start();
        this.f140393f.animate().scaleX(1.0f).scaleY(1.0f).setDuration(150L).start();
        ValueAnimator valueAnimator = this.f140403s;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.C, "color", this.f140408x, this.f140407w);
        this.f140403s = objectAnimatorOfInt;
        objectAnimatorOfInt.setDuration(150L);
        ValueAnimator valueAnimator2 = this.f140403s;
        ArgbEvaluator argbEvaluator = b.f140495a;
        valueAnimator2.setEvaluator(argbEvaluator);
        this.f140403s.start();
        if (this.f140406v != 0) {
            ValueAnimator valueAnimator3 = this.f140402r;
            if (valueAnimator3 != null) {
                valueAnimator3.cancel();
            }
            ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this.D, "color", 0, this.f140406v);
            this.f140402r = objectAnimatorOfInt2;
            objectAnimatorOfInt2.setDuration(150L);
            this.f140402r.setEvaluator(argbEvaluator);
            this.f140402r.start();
        }
    }

    public List<Float> getSubProgress() {
        return this.f140395h.getSubProgress();
    }

    public void h() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "showLoading", null);
        View view = this.f140394g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/mmsight/ui/MMSightRecordButton", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/mmsight/ui/MMSightRecordButton", "showLoading", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public void i(int i16, int i17, int i18, int i19, x xVar) {
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MMSightRecordButton", "startProgress, initProgress: %s, maxProgress: %s, duration: %s, callback: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(i18), xVar);
        this.f140396i = true;
        this.f140395h.setInitProgress(i16);
        this.f140395h.setMaxProgress(i17);
        this.f140395h.setDuration(i18);
        if (!this.I) {
            this.f140395h.setVisibility(0);
        }
        this.f140395h.setCircularColor(i19);
        this.f140395h.setProgressCallback(new z(this, xVar));
        MMSightCircularProgressBar mMSightCircularProgressBar = this.f140395h;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightCircularProgressBar", "start, initProgress: %s, maxProgress: %s, duration: %s currentProgress:%s", Integer.valueOf(mMSightCircularProgressBar.f140381r), Integer.valueOf(mMSightCircularProgressBar.f140382s), Integer.valueOf(mMSightCircularProgressBar.f140383t), Float.valueOf(mMSightCircularProgressBar.f140380q));
        mMSightCircularProgressBar.f140384u = true;
        e2 e2Var = mMSightCircularProgressBar.f140386w;
        if (e2Var != null) {
            e2Var.f140522g = false;
            e2Var.f140519d = 0L;
            mMSightCircularProgressBar.f140386w = null;
        }
        e2 e2Var2 = new e2(mMSightCircularProgressBar.f140380q, mMSightCircularProgressBar.f140382s, mMSightCircularProgressBar.f140383t);
        mMSightCircularProgressBar.f140386w = e2Var2;
        w wVar = new w(mMSightCircularProgressBar);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProgressHandlerAnimator", "setAnimationCallback: %s", wVar);
        e2Var2.f140523h = wVar;
        e2 e2Var3 = mMSightCircularProgressBar.f140386w;
        e2Var3.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProgressHandlerAnimator", "Start", null);
        e2Var3.f140522g = true;
        boolean z16 = x8.f182599a;
        e2Var3.f140519d = SystemClock.elapsedRealtime();
        e2Var3.f140516a.c(20L, 20L);
    }

    public final void j(AnimatorListenerAdapter animatorListenerAdapter) {
        this.f140399o = true;
        ViewPropertyAnimator viewPropertyAnimator = this.f140400p;
        if (viewPropertyAnimator != null) {
            viewPropertyAnimator.cancel();
            this.f140400p = null;
        }
        ViewPropertyAnimator viewPropertyAnimatorScaleY = this.f140392e.animate().scaleX(0.5f).scaleY(0.5f);
        this.f140400p = viewPropertyAnimatorScaleY;
        viewPropertyAnimatorScaleY.setListener(new a0(this, animatorListenerAdapter)).setDuration(150L).start();
        ViewPropertyAnimator viewPropertyAnimator2 = this.f140401q;
        if (viewPropertyAnimator2 != null) {
            viewPropertyAnimator2.cancel();
            this.f140401q = null;
        }
        ViewPropertyAnimator viewPropertyAnimatorAnimate = this.f140393f.animate();
        float f16 = N;
        ViewPropertyAnimator viewPropertyAnimatorScaleY2 = viewPropertyAnimatorAnimate.scaleX(f16).scaleY(f16);
        this.f140401q = viewPropertyAnimatorScaleY2;
        viewPropertyAnimatorScaleY2.setDuration(150L).start();
        if (this.f140406v != 0) {
            ValueAnimator valueAnimator = this.f140402r;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(this.D, "color", this.f140406v, 0);
            this.f140402r = objectAnimatorOfInt;
            objectAnimatorOfInt.setDuration(150L);
            this.f140402r.setEvaluator(b.f140495a);
            this.f140402r.start();
        }
        ValueAnimator valueAnimator2 = this.f140403s;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
        ObjectAnimator objectAnimatorOfInt2 = ObjectAnimator.ofInt(this.C, "color", this.f140407w, this.f140408x);
        this.f140403s = objectAnimatorOfInt2;
        objectAnimatorOfInt2.setDuration(150L);
        this.f140403s.setEvaluator(b.f140495a);
        this.f140403s.start();
    }

    public void k() {
        if (!this.f140396i || this.f140405u) {
            return;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 0, 0.0f, 0.0f, 0);
        motionEventObtain.setAction(3);
        onTouchEvent(motionEventObtain);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r11) {
        /*
            Method dump skipped, instructions count: 290
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mmsight.ui.MMSightRecordButton.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setErrorPressCallback(g0 g0Var) {
        this.B = g0Var;
    }

    public void setHighLightOuter(int i16) {
        this.f140406v = i16;
        Drawable drawable = this.D;
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i16);
        }
    }

    public void setInnerColor(int i16) {
        Drawable drawable = this.C;
        if (drawable instanceof GradientDrawable) {
            ((GradientDrawable) drawable).setColor(i16);
        }
    }

    public void setLongPressCallback(h0 h0Var) {
        this.f140410z = h0Var;
    }

    public void setLongPressScrollCallback(i0 i0Var) {
        this.A = i0Var;
    }

    public void setSimpleTapCallback(j0 j0Var) {
        this.f140409y = j0Var;
    }

    public void setTouchEnable(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "setTouchEnable: %s", Boolean.valueOf(z16));
        this.F = z16;
    }

    @Override // android.view.View
    public void setVisibility(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMSightRecordButton", "setVisibility, isAnimating: %s", Boolean.valueOf(this.f140399o));
        if (this.f140399o) {
            postDelayed(new c0(this, i16), 150L);
        } else {
            super.setVisibility(i16);
        }
    }

    public MMSightRecordButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f140391d = -1L;
        this.f140396i = false;
        this.f140397m = false;
        this.f140398n = false;
        this.f140399o = false;
        this.f140405u = false;
        this.f140407w = -1;
        this.f140408x = -2130706433;
        this.E = -1.0f;
        this.F = true;
        this.G = false;
        this.H = false;
        this.I = false;
        this.f140390J = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        this.K = new d0(this);
        this.L = new e0(this);
        e();
    }
}
