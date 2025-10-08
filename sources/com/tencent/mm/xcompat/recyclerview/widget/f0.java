package com.tencent.mm.xcompat.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.animation.DecelerateInterpolator;
import android.view.animation.LinearInterpolator;

/* loaded from: classes14.dex */
public class f0 extends t1 {

    /* renamed from: j, reason: collision with root package name */
    public PointF f201134j;

    /* renamed from: k, reason: collision with root package name */
    public final DisplayMetrics f201135k;

    /* renamed from: m, reason: collision with root package name */
    public float f201137m;

    /* renamed from: h, reason: collision with root package name */
    public final LinearInterpolator f201132h = new LinearInterpolator();

    /* renamed from: i, reason: collision with root package name */
    public final DecelerateInterpolator f201133i = new DecelerateInterpolator();

    /* renamed from: l, reason: collision with root package name */
    public boolean f201136l = false;

    /* renamed from: n, reason: collision with root package name */
    public int f201138n = 0;

    /* renamed from: o, reason: collision with root package name */
    public int f201139o = 0;

    public f0(Context context) {
        this.f201135k = context.getResources().getDisplayMetrics();
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0015  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0063  */
    @Override // com.tencent.mm.xcompat.recyclerview.widget.t1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(android.view.View r11, com.tencent.mm.xcompat.recyclerview.widget.u1 r12, com.tencent.mm.xcompat.recyclerview.widget.r1 r13) {
        /*
            r10 = this;
            android.graphics.PointF r12 = r10.f201134j
            r0 = 1
            r1 = -1
            r2 = 0
            r3 = 0
            if (r12 == 0) goto L15
            float r12 = r12.x
            int r12 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r12 != 0) goto Lf
            goto L15
        Lf:
            if (r12 <= 0) goto L13
            r9 = r0
            goto L16
        L13:
            r9 = r1
            goto L16
        L15:
            r9 = r3
        L16:
            com.tencent.mm.xcompat.recyclerview.widget.g1 r12 = r10.f201260c
            if (r12 == 0) goto L51
            boolean r4 = r12.b()
            if (r4 != 0) goto L21
            goto L51
        L21:
            android.view.ViewGroup$LayoutParams r4 = r11.getLayoutParams()
            com.tencent.mm.xcompat.recyclerview.widget.RecyclerView$LayoutParams r4 = (com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.LayoutParams) r4
            int r5 = r11.getLeft()
            int r6 = r12.j(r11)
            int r5 = r5 - r6
            int r6 = r4.leftMargin
            int r5 = r5 - r6
            int r6 = r11.getRight()
            int r7 = r12.p(r11)
            int r6 = r6 + r7
            int r4 = r4.rightMargin
            int r6 = r6 + r4
            int r7 = r12.l()
            int r4 = r12.f201154l
            int r12 = r12.m()
            int r8 = r4 - r12
            r4 = r10
            int r12 = r4.d(r5, r6, r7, r8, r9)
            goto L52
        L51:
            r12 = r3
        L52:
            android.graphics.PointF r4 = r10.f201134j
            if (r4 == 0) goto L63
            float r4 = r4.y
            int r2 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r2 != 0) goto L5d
            goto L63
        L5d:
            if (r2 <= 0) goto L61
            r9 = r0
            goto L64
        L61:
            r9 = r1
            goto L64
        L63:
            r9 = r3
        L64:
            com.tencent.mm.xcompat.recyclerview.widget.g1 r1 = r10.f201260c
            if (r1 == 0) goto La0
            boolean r2 = r1.c()
            if (r2 != 0) goto L6f
            goto La0
        L6f:
            android.view.ViewGroup$LayoutParams r2 = r11.getLayoutParams()
            com.tencent.mm.xcompat.recyclerview.widget.RecyclerView$LayoutParams r2 = (com.tencent.mm.xcompat.recyclerview.widget.RecyclerView.LayoutParams) r2
            int r3 = r11.getTop()
            int r4 = r1.q(r11)
            int r3 = r3 - r4
            int r4 = r2.topMargin
            int r5 = r3 - r4
            int r3 = r11.getBottom()
            int r11 = r1.f(r11)
            int r3 = r3 + r11
            int r11 = r2.bottomMargin
            int r6 = r3 + r11
            int r7 = r1.n()
            int r11 = r1.f201155m
            int r1 = r1.k()
            int r8 = r11 - r1
            r4 = r10
            int r3 = r4.d(r5, r6, r7, r8, r9)
        La0:
            int r11 = r12 * r12
            int r1 = r3 * r3
            int r11 = r11 + r1
            double r1 = (double) r11
            double r1 = java.lang.Math.sqrt(r1)
            int r11 = (int) r1
            int r11 = r10.f(r11)
            double r1 = (double) r11
            r4 = 4599717252057688074(0x3fd57a786c22680a, double:0.3356)
            double r1 = r1 / r4
            double r1 = java.lang.Math.ceil(r1)
            int r11 = (int) r1
            if (r11 <= 0) goto Lcb
            int r12 = -r12
            int r1 = -r3
            android.view.animation.DecelerateInterpolator r2 = r10.f201133i
            r13.f201246a = r12
            r13.f201247b = r1
            r13.f201248c = r11
            r13.f201250e = r2
            r13.f201251f = r0
        Lcb:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.xcompat.recyclerview.widget.f0.b(android.view.View, com.tencent.mm.xcompat.recyclerview.widget.u1, com.tencent.mm.xcompat.recyclerview.widget.r1):void");
    }

    public int d(int i16, int i17, int i18, int i19, int i26) {
        if (i26 == -1) {
            return i18 - i16;
        }
        if (i26 != 0) {
            if (i26 == 1) {
                return i19 - i17;
            }
            throw new IllegalArgumentException("snap preference should be one of the constants defined in SmoothScroller, starting with SNAP_");
        }
        int i27 = i18 - i16;
        if (i27 > 0) {
            return i27;
        }
        int i28 = i19 - i17;
        if (i28 < 0) {
            return i28;
        }
        return 0;
    }

    public float e(DisplayMetrics displayMetrics) {
        return 25.0f / displayMetrics.densityDpi;
    }

    public int f(int i16) {
        float fAbs = Math.abs(i16);
        if (!this.f201136l) {
            this.f201137m = e(this.f201135k);
            this.f201136l = true;
        }
        return (int) Math.ceil(fAbs * this.f201137m);
    }
}
