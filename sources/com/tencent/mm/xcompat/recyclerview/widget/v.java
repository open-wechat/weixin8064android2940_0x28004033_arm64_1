package com.tencent.mm.xcompat.recyclerview.widget;

import android.R;
import android.animation.ValueAnimator;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import java.util.ArrayList;
import java.util.List;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class v extends d1 implements j1 {
    public static final int[] C = {R.attr.state_pressed};
    public static final int[] D = new int[0];
    public int A;
    public final Runnable B;

    /* renamed from: a, reason: collision with root package name */
    public final int f201282a;

    /* renamed from: b, reason: collision with root package name */
    public final int f201283b;

    /* renamed from: c, reason: collision with root package name */
    public final StateListDrawable f201284c;

    /* renamed from: d, reason: collision with root package name */
    public final Drawable f201285d;

    /* renamed from: e, reason: collision with root package name */
    public final int f201286e;

    /* renamed from: f, reason: collision with root package name */
    public final int f201287f;

    /* renamed from: g, reason: collision with root package name */
    public final StateListDrawable f201288g;

    /* renamed from: h, reason: collision with root package name */
    public final Drawable f201289h;

    /* renamed from: i, reason: collision with root package name */
    public final int f201290i;

    /* renamed from: j, reason: collision with root package name */
    public final int f201291j;

    /* renamed from: k, reason: collision with root package name */
    public int f201292k;

    /* renamed from: l, reason: collision with root package name */
    public int f201293l;

    /* renamed from: m, reason: collision with root package name */
    public float f201294m;

    /* renamed from: n, reason: collision with root package name */
    public int f201295n;

    /* renamed from: o, reason: collision with root package name */
    public int f201296o;

    /* renamed from: p, reason: collision with root package name */
    public float f201297p;

    /* renamed from: s, reason: collision with root package name */
    public RecyclerView f201300s;

    /* renamed from: z, reason: collision with root package name */
    public final ValueAnimator f201307z;

    /* renamed from: q, reason: collision with root package name */
    public int f201298q = 0;

    /* renamed from: r, reason: collision with root package name */
    public int f201299r = 0;

    /* renamed from: t, reason: collision with root package name */
    public boolean f201301t = false;

    /* renamed from: u, reason: collision with root package name */
    public boolean f201302u = false;

    /* renamed from: v, reason: collision with root package name */
    public int f201303v = 0;

    /* renamed from: w, reason: collision with root package name */
    public int f201304w = 0;

    /* renamed from: x, reason: collision with root package name */
    public final int[] f201305x = new int[2];

    /* renamed from: y, reason: collision with root package name */
    public final int[] f201306y = new int[2];

    public v(RecyclerView recyclerView, StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2, int i16, int i17, int i18) {
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        this.f201307z = valueAnimatorOfFloat;
        this.A = 0;
        r rVar = new r(this);
        this.B = rVar;
        s sVar = new s(this);
        this.f201284c = stateListDrawable;
        this.f201285d = drawable;
        this.f201288g = stateListDrawable2;
        this.f201289h = drawable2;
        this.f201286e = Math.max(i16, stateListDrawable.getIntrinsicWidth());
        this.f201287f = Math.max(i16, drawable.getIntrinsicWidth());
        this.f201290i = Math.max(i16, stateListDrawable2.getIntrinsicWidth());
        this.f201291j = Math.max(i16, drawable2.getIntrinsicWidth());
        this.f201282a = i17;
        this.f201283b = i18;
        stateListDrawable.setAlpha(255);
        drawable.setAlpha(255);
        valueAnimatorOfFloat.addListener(new t(this));
        valueAnimatorOfFloat.addUpdateListener(new u(this));
        RecyclerView recyclerView4 = this.f201300s;
        if (recyclerView4 == recyclerView) {
            return;
        }
        if (recyclerView4 != null) {
            g1 g1Var = recyclerView4.f201031t;
            if (g1Var != null) {
                e0 e0Var = (e0) g1Var;
                if (e0Var.f201123v == null && (recyclerView3 = e0Var.f201144b) != null) {
                    recyclerView3.i("Cannot remove item decoration during a scroll  or layout");
                }
            }
            ArrayList arrayList = recyclerView4.f201035v;
            arrayList.remove(this);
            if (arrayList.isEmpty()) {
                recyclerView4.setWillNotDraw(recyclerView4.getOverScrollMode() == 2);
            }
            recyclerView4.N();
            recyclerView4.requestLayout();
            RecyclerView recyclerView5 = this.f201300s;
            recyclerView5.f201037w.remove(this);
            if (recyclerView5.f201039x == this) {
                recyclerView5.f201039x = null;
            }
            List list = this.f201300s.A1;
            if (list != null) {
                ((ArrayList) list).remove(sVar);
            }
            this.f201300s.removeCallbacks(rVar);
        }
        this.f201300s = recyclerView;
        if (recyclerView != null) {
            g1 g1Var2 = recyclerView.f201031t;
            if (g1Var2 != null) {
                e0 e0Var2 = (e0) g1Var2;
                if (e0Var2.f201123v == null && (recyclerView2 = e0Var2.f201144b) != null) {
                    recyclerView2.i("Cannot add item decoration during a scroll  or layout");
                }
            }
            ArrayList arrayList2 = recyclerView.f201035v;
            if (arrayList2.isEmpty()) {
                recyclerView.setWillNotDraw(false);
            }
            arrayList2.add(this);
            recyclerView.N();
            recyclerView.requestLayout();
            this.f201300s.f201037w.add(this);
            this.f201300s.h(sVar);
        }
    }

    public boolean a(float f16, float f17) {
        if (f17 >= this.f201299r - this.f201290i) {
            int i16 = this.f201296o;
            int i17 = this.f201295n;
            if (f16 >= i16 - (i17 / 2) && f16 <= i16 + (i17 / 2)) {
                return true;
            }
        }
        return false;
    }

    public boolean b(float f16, float f17) {
        RecyclerView recyclerView = this.f201300s;
        WeakHashMap weakHashMap = g4.o1.f235921a;
        boolean z16 = g4.y0.d(recyclerView) == 1;
        int i16 = this.f201286e;
        if (z16) {
            if (f16 > i16) {
                return false;
            }
        } else if (f16 < this.f201298q - i16) {
            return false;
        }
        int i17 = this.f201293l;
        int i18 = this.f201292k / 2;
        return f17 >= ((float) (i17 - i18)) && f17 <= ((float) (i17 + i18));
    }

    public void c(int i16) {
        Runnable runnable = this.B;
        StateListDrawable stateListDrawable = this.f201284c;
        if (i16 == 2 && this.f201303v != 2) {
            stateListDrawable.setState(C);
            this.f201300s.removeCallbacks(runnable);
        }
        if (i16 == 0) {
            this.f201300s.invalidate();
        } else {
            d();
        }
        if (this.f201303v == 2 && i16 != 2) {
            stateListDrawable.setState(D);
            this.f201300s.removeCallbacks(runnable);
            this.f201300s.postDelayed(runnable, 1200);
        } else if (i16 == 1) {
            this.f201300s.removeCallbacks(runnable);
            this.f201300s.postDelayed(runnable, 1500);
        }
        this.f201303v = i16;
    }

    public void d() {
        int i16 = this.A;
        ValueAnimator valueAnimator = this.f201307z;
        if (i16 != 0) {
            if (i16 != 3) {
                return;
            } else {
                valueAnimator.cancel();
            }
        }
        this.A = 1;
        valueAnimator.setFloatValues(((Float) valueAnimator.getAnimatedValue()).floatValue(), 1.0f);
        valueAnimator.setDuration(500L);
        valueAnimator.setStartDelay(0L);
        valueAnimator.start();
    }
}
