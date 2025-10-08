package com.tencent.mm.plugin.appbrand.page;

import android.animation.ObjectAnimator;
import android.content.Context;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.animation.DecelerateInterpolator;
import android.widget.FrameLayout;
import android.widget.ImageView;

/* loaded from: classes8.dex */
public abstract class h8 extends FrameLayout {

    /* renamed from: d, reason: collision with root package name */
    public View f81613d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f81614e;

    /* renamed from: f, reason: collision with root package name */
    public FrameLayout f81615f;

    /* renamed from: g, reason: collision with root package name */
    public final int f81616g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f81617h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f81618i;

    /* renamed from: m, reason: collision with root package name */
    public boolean f81619m;

    /* renamed from: n, reason: collision with root package name */
    public boolean f81620n;

    /* renamed from: o, reason: collision with root package name */
    public boolean f81621o;

    /* renamed from: p, reason: collision with root package name */
    public int f81622p;

    /* renamed from: q, reason: collision with root package name */
    public int f81623q;

    /* renamed from: r, reason: collision with root package name */
    public int f81624r;

    /* renamed from: s, reason: collision with root package name */
    public boolean f81625s;

    /* renamed from: t, reason: collision with root package name */
    public ObjectAnimator f81626t;

    public h8(Context context) {
        super(context);
        this.f81617h = true;
        this.f81618i = false;
        this.f81619m = false;
        this.f81620n = false;
        this.f81621o = false;
        this.f81625s = false;
        this.f81626t = null;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f81616g = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    private int getMaxOverScrollDistance() {
        return getHeight();
    }

    public final void a() {
        c();
        b(0);
        if (this.f81619m) {
            i8 i8Var = (i8) this;
            ImageView imageView = i8Var.D;
            if (imageView == null || imageView.getDrawable() == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPullDownWebView", "stopLoadingAnimation but drawable is null, try protect", null);
            } else {
                ((AnimationDrawable) i8Var.D.getDrawable()).stop();
                ((AnimationDrawable) i8Var.D.getDrawable()).selectDrawable(0);
                ((AnimationDrawable) i8Var.E.getDrawable()).stop();
                ((AnimationDrawable) i8Var.E.getDrawable()).selectDrawable(0);
                ((AnimationDrawable) i8Var.F.getDrawable()).stop();
                ((AnimationDrawable) i8Var.F.getDrawable()).selectDrawable(0);
            }
        }
        this.f81620n = false;
        this.f81619m = false;
        this.f81621o = false;
    }

    public final void b(int i16) {
        int translationY = (int) this.f81615f.getTranslationY();
        if (translationY == i16) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPullDownView", "fastScrollTo from = %s, to = %s", Integer.valueOf(translationY), Integer.valueOf(i16));
        ObjectAnimator objectAnimator = this.f81626t;
        if (objectAnimator != null) {
            objectAnimator.cancel();
        }
        long jAbs = (long) ((Math.abs(translationY - i16) / getStayHeight()) * 250.0f);
        ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(this.f81615f, "translationY", translationY, i16);
        objectAnimatorOfFloat.setDuration(Math.min(jAbs, 250L));
        objectAnimatorOfFloat.setInterpolator(new DecelerateInterpolator());
        objectAnimatorOfFloat.start();
        objectAnimatorOfFloat.addUpdateListener(new g8(this));
        this.f81626t = objectAnimatorOfFloat;
    }

    public abstract void c();

    public final void d() {
        if (this.f81614e == null) {
            FrameLayout frameLayout = new FrameLayout(getContext());
            this.f81614e = frameLayout;
            frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
            addView(this.f81614e, getChildCount() > 0 ? 0 : -1);
        }
    }

    public abstract void e(int i16);

    public final void f() {
        c();
        b(getStayHeight());
        if (!this.f81619m) {
            i8 i8Var = (i8) this;
            if (i8Var.A == null) {
                i8Var.c();
            }
            ImageView imageView = i8Var.D;
            if (imageView == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandPullDownWebView", "startLoadingAnimation, mLoading0 is null", null);
            } else {
                if (imageView.getDrawable() == null) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPullDownWebView", "startLoadingAnimation but drawable is null, try protect", null);
                    i8Var.j();
                    i8Var.B.setTextColor(-16777216);
                    i8Var.B.setAlpha(0.2f);
                }
                ((AnimationDrawable) i8Var.D.getDrawable()).start();
                ((AnimationDrawable) i8Var.E.getDrawable()).start();
                ((AnimationDrawable) i8Var.F.getDrawable()).start();
            }
            j8 j8Var = i8Var.f81651u;
            if (j8Var != null) {
                a aVar = ((a$$a) j8Var).f81331a;
                if (aVar.F() != null) {
                    ((com.tencent.luggage.sdk.jsapi.component.b) aVar.F()).d("onPullDownRefresh", null, new int[]{((com.tencent.luggage.sdk.jsapi.component.b) aVar.F()).getComponentId()});
                }
            }
            i8Var.H = System.currentTimeMillis();
        }
        this.f81620n = true;
        this.f81619m = true;
        this.f81621o = true;
    }

    public int getOpenHeight() {
        return this.f81613d.getHeight();
    }

    public int getPullDownBackgroundColor() {
        FrameLayout frameLayout = this.f81614e;
        if (frameLayout == null) {
            return 0;
        }
        Drawable background = frameLayout.getBackground();
        if (background instanceof ColorDrawable) {
            return ((ColorDrawable) background).getColor();
        }
        return 0;
    }

    public int getStayHeight() {
        View view = this.f81613d;
        if (view == null) {
            return 0;
        }
        return view.getHeight();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (this.f81617h) {
            return this.f81621o;
        }
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f81620n = false;
            this.f81625s = false;
            return false;
        }
        if (action == 2 && this.f81620n) {
            return true;
        }
        if (action != 0) {
            if (action == 2 && ((i8) this).f81656z.A0()) {
                if (!this.f81625s) {
                    this.f81622p = (int) motionEvent.getX();
                    this.f81623q = (int) motionEvent.getY();
                    this.f81624r = (int) motionEvent.getY();
                    this.f81620n = false;
                    this.f81625s = true;
                    return false;
                }
                int x16 = (int) motionEvent.getX();
                int y16 = (int) motionEvent.getY();
                int i16 = x16 - this.f81622p;
                int i17 = y16 - this.f81623q;
                if (Math.abs(i17) > this.f81616g && Math.abs(i17) > Math.abs(i16) && i17 > 0) {
                    this.f81622p = x16;
                    this.f81623q = y16;
                    this.f81620n = true;
                    this.f81625s = false;
                    return true;
                }
            }
        } else if (((i8) this).f81656z.A0()) {
            this.f81622p = (int) motionEvent.getX();
            this.f81623q = (int) motionEvent.getY();
            this.f81624r = (int) motionEvent.getY();
            this.f81620n = false;
            this.f81625s = true;
        }
        return this.f81620n || this.f81621o;
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x0080  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean onTouchEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            boolean r0 = r4.f81617h
            if (r0 == 0) goto Le
            boolean r5 = r4.f81621o
            if (r5 == 0) goto Lb
            r4.a()
        Lb:
            boolean r5 = r4.f81621o
            return r5
        Le:
            int r0 = r5.getAction()
            r1 = 0
            if (r0 != 0) goto L1c
            int r0 = r5.getEdgeFlags()
            if (r0 == 0) goto L1c
            return r1
        L1c:
            int r0 = r5.getAction()
            r2 = 1
            if (r0 == 0) goto La5
            if (r0 == r2) goto L80
            r3 = 2
            if (r0 == r3) goto L2d
            r5 = 3
            if (r0 == r5) goto L80
            goto Lb5
        L2d:
            boolean r0 = r4.f81620n
            if (r0 != 0) goto L35
            boolean r0 = r4.f81621o
            if (r0 == 0) goto Lb5
        L35:
            boolean r0 = r4.f81625s
            if (r0 != 0) goto L51
            float r0 = r5.getY()
            int r0 = (int) r0
            r4.f81623q = r0
            float r0 = r5.getX()
            int r0 = (int) r0
            r4.f81622p = r0
            float r5 = r5.getY()
            int r5 = (int) r5
            r4.f81624r = r5
            r4.f81625s = r2
            return r2
        L51:
            float r5 = r5.getY()
            int r5 = (int) r5
            int r0 = r4.f81624r
            int r5 = r5 - r0
            int r5 = r5 >> r2
            int r0 = r4.getMaxOverScrollDistance()
            if (r5 <= r0) goto L61
            r5 = r0
        L61:
            boolean r0 = r4.f81619m
            if (r0 == 0) goto L6a
            int r0 = r4.getStayHeight()
            int r5 = r5 + r0
        L6a:
            int r5 = java.lang.Math.max(r5, r1)
            int r0 = r4.getMaxOverScrollDistance()
            int r0 = java.lang.Math.min(r0, r5)
            android.widget.FrameLayout r1 = r4.f81615f
            float r0 = (float) r0
            r1.setTranslationY(r0)
            r4.e(r5)
            return r2
        L80:
            r4.f81625s = r1
            android.widget.FrameLayout r5 = r4.f81615f
            float r5 = r5.getTranslationY()
            int r0 = r4.getOpenHeight()
            float r0 = (float) r0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 <= 0) goto L99
            boolean r5 = r4.f81618i
            if (r5 == 0) goto L99
            r4.f()
            return r2
        L99:
            boolean r5 = r4.f81620n
            if (r5 != 0) goto La1
            boolean r5 = r4.f81621o
            if (r5 == 0) goto Lb5
        La1:
            r4.a()
            return r2
        La5:
            r0 = r4
            com.tencent.mm.plugin.appbrand.page.i8 r0 = (com.tencent.mm.plugin.appbrand.page.i8) r0
            com.tencent.mm.plugin.appbrand.page.za r0 = r0.f81656z
            boolean r0 = r0.A0()
            if (r0 != 0) goto Lb6
            boolean r0 = r4.f81621o
            if (r0 == 0) goto Lb5
            goto Lb6
        Lb5:
            return r1
        Lb6:
            float r0 = r5.getY()
            int r0 = (int) r0
            r4.f81623q = r0
            float r0 = r5.getX()
            int r0 = (int) r0
            r4.f81622p = r0
            float r5 = r5.getY()
            int r5 = (int) r5
            r4.f81624r = r5
            r4.f81625s = r2
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.page.h8.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public final void setBackgroundView(View view) {
        this.f81613d = view;
        d();
        this.f81614e.addView(view);
    }

    public final void setContentView(View view) {
        FrameLayout frameLayout = new FrameLayout(getContext());
        this.f81615f = frameLayout;
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.f81615f.addView(view);
        addView(this.f81615f);
    }

    public void setNeedStay(boolean z16) {
        this.f81618i = z16;
    }

    public void setPullDownBackgroundColor(int i16) {
        if (this.f81614e == null) {
            if (i16 == 0) {
                return;
            } else {
                d();
            }
        }
        this.f81614e.setBackgroundColor(i16);
    }

    public void setPullDownEnabled(boolean z16) {
        this.f81617h = !z16;
    }
}
