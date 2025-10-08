package com.tencent.mm.plugin.webview.luggage;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.xweb.WebView;

/* loaded from: classes6.dex */
public abstract class w1 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f172611d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f172612e;

    /* renamed from: f, reason: collision with root package name */
    public View f172613f;

    /* renamed from: g, reason: collision with root package name */
    public FrameLayout f172614g;

    /* renamed from: h, reason: collision with root package name */
    public final int f172615h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f172616i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f172617m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f172618n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f172619o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f172620p;

    /* renamed from: q, reason: collision with root package name */
    public int f172621q;

    /* renamed from: r, reason: collision with root package name */
    public int f172622r;

    /* renamed from: s, reason: collision with root package name */
    public int f172623s;

    /* renamed from: t, reason: collision with root package name */
    public ObjectAnimator f172624t;

    public w1(Context context) {
        super(context);
        this.f172616i = true;
        this.f172617m = false;
        this.f172618n = false;
        this.f172619o = false;
        this.f172620p = false;
        this.f172624t = null;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f172615h = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    public final boolean a() {
        this.f172613f.getScrollY();
        this.f172613f.getTop();
        View view = this.f172613f;
        return view instanceof WebView ? ((WebView) view).getWebScrollY() == 0 : view instanceof RecyclerView ? ((LinearLayoutManager) ((RecyclerView) view).getLayoutManager()).w() == 0 && this.f172613f.getScrollY() == 0 : view.getScrollY() == 0;
    }

    public void b() {
        c(0);
        this.f172619o = false;
        this.f172618n = false;
        this.f172620p = false;
    }

    public final void c(int i16) {
        int translationY = (int) this.f172614g.getTranslationY();
        if (translationY == i16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPullDownView", "fastScrollTo from = %s, to = %s", Integer.valueOf(translationY), Integer.valueOf(i16));
        ObjectAnimator objectAnimator = this.f172624t;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        long jAbs = (long) ((Math.abs(translationY - i16) / getStayHeight()) * 250.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f172614g, "translationY", translationY, i16);
        objectAnimatorOfFloat.setDuration(Math.min(jAbs, 250L));
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addUpdateListener(new v1(this));
        this.f172624t = objectAnimatorOfFloat;
    }

    public void d(int i16) {
    }

    public void e() {
    }

    public void f(View view, View view2) {
        removeAllViews();
        this.f172611d = view;
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f172612e = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f172612e.addView(view);
        this.f172613f = view2;
        FrameLayout frameLayout2 = new FrameLayout(getContext());
        this.f172614g = frameLayout2;
        frameLayout2.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f172614g.addView(view2);
        addView(this.f172612e);
        addView(this.f172614g);
    }

    public int getMaxOverScrollDistance() {
        return getHeight();
    }

    public int getOpenHeight() {
        return this.f172611d.getHeight();
    }

    public int getStayHeight() {
        return this.f172611d.getHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f172616i) {
            return this.f172620p;
        }
        int action = motionEvent.getAction();
        if (action != 3 && action != 1) {
            if (this.f172619o) {
                return true;
            }
            if (action != 0) {
                if (action == 2 && a()) {
                    int x16 = (int) motionEvent.getX();
                    int y16 = (int) motionEvent.getY();
                    int i16 = x16 - this.f172621q;
                    int i17 = y16 - this.f172622r;
                    if (Math.abs(i17) > this.f172615h && Math.abs(i17) > Math.abs(i16) && i17 > 0) {
                        this.f172619o = true;
                        return true;
                    }
                }
            } else if (a()) {
                this.f172621q = (int) motionEvent.getX();
                this.f172622r = (int) motionEvent.getY();
                this.f172623s = (int) motionEvent.getY();
            }
        }
        return false;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.f172616i) {
            if (this.f172620p) {
                b();
            }
            return this.f172620p;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.f172623s = (int) motionEvent.getY();
            return true;
        }
        if (action != 1) {
            if (action == 2) {
                int y16 = (((int) motionEvent.getY()) - this.f172623s) >> 1;
                int maxOverScrollDistance = getMaxOverScrollDistance();
                if (y16 > maxOverScrollDistance) {
                    y16 = maxOverScrollDistance;
                }
                if (this.f172618n) {
                    y16 += getStayHeight();
                }
                int iMax = Math.max(y16, 0);
                this.f172614g.setTranslationY(Math.min(getMaxOverScrollDistance(), iMax));
                d(iMax);
                return true;
            }
            if (action != 3) {
                return false;
            }
        }
        if (this.f172614g.getTranslationY() <= getOpenHeight() || !this.f172617m) {
            b();
        } else {
            c(getStayHeight());
            if (!this.f172618n) {
                e();
            }
            this.f172619o = true;
            this.f172618n = true;
            this.f172620p = true;
        }
        return true;
    }

    public void setNeedStay(boolean z16) {
        this.f172617m = z16;
    }

    public void setPullDownBackgroundColor(int i16) {
        this.f172612e.setBackgroundColor(i16);
    }

    public void setPullDownEnabled(boolean z16) {
        this.f172616i = !z16;
    }
}
