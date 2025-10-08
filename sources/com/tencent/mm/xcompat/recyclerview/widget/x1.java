package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.animation.Interpolator;
import android.widget.OverScroller;
import java.util.Arrays;
import java.util.WeakHashMap;

/* loaded from: classes14.dex */
public class x1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f201312d;

    /* renamed from: e, reason: collision with root package name */
    public int f201313e;

    /* renamed from: f, reason: collision with root package name */
    public OverScroller f201314f;

    /* renamed from: g, reason: collision with root package name */
    public Interpolator f201315g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f201316h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f201317i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ RecyclerView f201318m;

    public x1(RecyclerView recyclerView) {
        this.f201318m = recyclerView;
        Interpolator interpolator = RecyclerView.Z1;
        this.f201315g = interpolator;
        this.f201316h = false;
        this.f201317i = false;
        this.f201314f = new OverScroller(recyclerView.getContext(), interpolator);
    }

    public void a(int i16, int i17) {
        RecyclerView recyclerView = this.f201318m;
        recyclerView.setScrollState(2);
        this.f201313e = 0;
        this.f201312d = 0;
        Interpolator interpolator = this.f201315g;
        Interpolator interpolator2 = RecyclerView.Z1;
        if (interpolator != interpolator2) {
            this.f201315g = interpolator2;
            this.f201314f = new OverScroller(recyclerView.getContext(), interpolator2);
        }
        this.f201314f.fling(0, 0, i16, i17, Integer.MIN_VALUE, Integer.MAX_VALUE, Integer.MIN_VALUE, Integer.MAX_VALUE);
        b();
    }

    public void b() {
        if (this.f201316h) {
            this.f201317i = true;
            return;
        }
        RecyclerView recyclerView = this.f201318m;
        recyclerView.removeCallbacks(this);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.m(recyclerView, this);
    }

    public void c(int i16, int i17, int i18, Interpolator interpolator) {
        RecyclerView recyclerView = this.f201318m;
        if (i18 == Integer.MIN_VALUE) {
            int iAbs = Math.abs(i16);
            int iAbs2 = Math.abs(i17);
            boolean z16 = iAbs > iAbs2;
            int width = z16 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z16) {
                iAbs = iAbs2;
            }
            i18 = Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }
        int i19 = i18;
        if (interpolator == null) {
            interpolator = RecyclerView.Z1;
        }
        if (this.f201315g != interpolator) {
            this.f201315g = interpolator;
            this.f201314f = new OverScroller(recyclerView.getContext(), interpolator);
        }
        this.f201313e = 0;
        this.f201312d = 0;
        recyclerView.setScrollState(2);
        this.f201314f.startScroll(0, 0, i16, i17, i19);
        b();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16;
        int i17;
        int i18;
        int i19;
        RecyclerView recyclerView = this.f201318m;
        if (recyclerView.f201031t == null) {
            recyclerView.removeCallbacks(this);
            this.f201314f.abortAnimation();
            return;
        }
        this.f201317i = false;
        this.f201316h = true;
        recyclerView.n();
        OverScroller overScroller = this.f201314f;
        if (overScroller.computeScrollOffset()) {
            int currX = overScroller.getCurrX();
            int currY = overScroller.getCurrY();
            int i26 = currX - this.f201312d;
            int i27 = currY - this.f201313e;
            this.f201312d = currX;
            this.f201313e = currY;
            int iM = recyclerView.m(i26, recyclerView.N, recyclerView.Q, recyclerView.getWidth());
            int iM2 = recyclerView.m(i27, recyclerView.P, recyclerView.R, recyclerView.getHeight());
            int[] iArr = recyclerView.K1;
            iArr[0] = 0;
            iArr[1] = 0;
            boolean zU = recyclerView.u(iM, iM2, iArr, null, 1);
            int[] iArr2 = recyclerView.K1;
            if (zU) {
                iM -= iArr2[0];
                iM2 -= iArr2[1];
            }
            if (recyclerView.getOverScrollMode() != 2) {
                recyclerView.l(iM, iM2);
            }
            if (recyclerView.f201029s != null) {
                iArr2[0] = 0;
                iArr2[1] = 0;
                recyclerView.a0(iM, iM2, iArr2);
                int i28 = iArr2[0];
                int i29 = iArr2[1];
                int i36 = iM - i28;
                int i37 = iM2 - i29;
                t1 t1Var = recyclerView.f201031t.f201147e;
                if (t1Var != null && !t1Var.f201261d && t1Var.f201262e) {
                    int iB = recyclerView.f201044y1.b();
                    if (iB == 0) {
                        t1Var.c();
                    } else if (t1Var.f201258a >= iB) {
                        t1Var.f201258a = iB - 1;
                        t1Var.a(i28, i29);
                    } else {
                        t1Var.a(i28, i29);
                    }
                }
                i19 = i28;
                i16 = i36;
                i17 = i37;
                i18 = i29;
            } else {
                i16 = iM;
                i17 = iM2;
                i18 = 0;
                i19 = 0;
            }
            if (!recyclerView.f201035v.isEmpty()) {
                recyclerView.invalidate();
            }
            int[] iArr3 = recyclerView.K1;
            iArr3[0] = 0;
            iArr3[1] = 0;
            int i38 = i18;
            recyclerView.v(i19, i18, i16, i17, null, 1, iArr3);
            int i39 = i16 - iArr2[0];
            int i46 = i17 - iArr2[1];
            if (i19 != 0 || i38 != 0) {
                recyclerView.w(i19, i38);
            }
            if (!recyclerView.awakenScrollBars()) {
                recyclerView.invalidate();
            }
            boolean z16 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i39 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i46 != 0));
            t1 t1Var2 = recyclerView.f201031t.f201147e;
            if ((t1Var2 != null && t1Var2.f201261d) || !z16) {
                b();
                z zVar = recyclerView.f201038w1;
                if (zVar != null) {
                    zVar.a(recyclerView, i19, i38);
                }
            } else {
                if (recyclerView.getOverScrollMode() != 2) {
                    int currVelocity = (int) overScroller.getCurrVelocity();
                    int i47 = i39 < 0 ? -currVelocity : i39 > 0 ? currVelocity : 0;
                    if (i46 < 0) {
                        currVelocity = -currVelocity;
                    } else if (i46 <= 0) {
                        currVelocity = 0;
                    }
                    if (i47 < 0) {
                        recyclerView.y();
                        if (recyclerView.N.isFinished()) {
                            recyclerView.N.onAbsorb(-i47);
                        }
                    } else if (i47 > 0) {
                        recyclerView.z();
                        if (recyclerView.Q.isFinished()) {
                            recyclerView.Q.onAbsorb(i47);
                        }
                    }
                    if (currVelocity < 0) {
                        recyclerView.A();
                        if (recyclerView.P.isFinished()) {
                            recyclerView.P.onAbsorb(-currVelocity);
                        }
                    } else if (currVelocity > 0) {
                        recyclerView.x();
                        if (recyclerView.R.isFinished()) {
                            recyclerView.R.onAbsorb(currVelocity);
                        }
                    }
                    if (i47 != 0 || currVelocity != 0) {
                        WeakHashMap weakHashMap = g4.o1.f235921a;
                        g4.x0.k(recyclerView);
                    }
                }
                if (RecyclerView.X1) {
                    x xVar = recyclerView.f201041x1;
                    int[] iArr4 = xVar.f201310c;
                    if (iArr4 != null) {
                        Arrays.fill(iArr4, -1);
                    }
                    xVar.f201311d = 0;
                }
            }
        }
        t1 t1Var3 = recyclerView.f201031t.f201147e;
        if (t1Var3 != null && t1Var3.f201261d) {
            t1Var3.a(0, 0);
        }
        this.f201316h = false;
        if (!this.f201317i) {
            recyclerView.setScrollState(0);
            recyclerView.o(1);
        } else {
            recyclerView.removeCallbacks(this);
            WeakHashMap weakHashMap2 = g4.o1.f235921a;
            g4.x0.m(recyclerView, this);
        }
    }
}
