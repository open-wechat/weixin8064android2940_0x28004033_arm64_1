package com.tencent.mm.plugin.finder.profile.widget;

import android.animation.ValueAnimator;
import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;

/* loaded from: classes3.dex */
public final class u2 extends androidx.recyclerview.widget.a3 {

    /* renamed from: d, reason: collision with root package name */
    public final float f117899d;

    /* renamed from: e, reason: collision with root package name */
    public float f117900e;

    /* renamed from: f, reason: collision with root package name */
    public float f117901f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f117902g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f117903h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ b4 f117904i;

    public u2(b4 b4Var) {
        this.f117904i = b4Var;
        this.f117899d = s65.x.a(b4Var.f117629b, -138.0f);
    }

    @Override // androidx.recyclerview.widget.a3, androidx.recyclerview.widget.s2
    public void a(RecyclerView rv5, MotionEvent e16) {
        View viewJ0;
        kotlin.jvm.internal.o.g(rv5, "rv");
        kotlin.jvm.internal.o.g(e16, "e");
        b4 b4Var = this.f117904i;
        RecyclerView recyclerView = b4Var.f117640m;
        if (recyclerView == null || (viewJ0 = recyclerView.j0(this.f117900e, this.f117901f)) == null) {
            return;
        }
        RecyclerView recyclerView2 = b4Var.f117640m;
        androidx.recyclerview.widget.h3 h3VarV0 = recyclerView2 != null ? recyclerView2.v0(viewJ0) : null;
        if (h3VarV0 instanceof w2) {
            int actionMasked = e16.getActionMasked();
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.f117902g && this.f117903h) {
                        e(e16.getX() - this.f117900e, (w2) h3VarV0);
                        return;
                    }
                    return;
                }
                if (actionMasked != 3) {
                    return;
                }
            }
            w2 w2Var = (w2) h3VarV0;
            float fMin = Math.min(e16.getX() - this.f117900e, 0.0f);
            float f16 = this.f117899d;
            float fMax = Math.max(fMin, f16);
            if (!(fMax < f16 / ((float) 2))) {
                f16 = 0.0f;
            }
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fMax, f16);
            kotlin.jvm.internal.o.f(valueAnimatorOfFloat, "ofFloat(...)");
            valueAnimatorOfFloat.setDuration(400L);
            valueAnimatorOfFloat.addUpdateListener(new s2(this, w2Var));
            valueAnimatorOfFloat.start();
            this.f117900e = 0.0f;
            this.f117901f = 0.0f;
            this.f117902g = false;
            this.f117903h = false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    @Override // androidx.recyclerview.widget.s2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean b(androidx.recyclerview.widget.RecyclerView r3, android.view.MotionEvent r4) {
        /*
            r2 = this;
            java.lang.String r0 = "rv"
            kotlin.jvm.internal.o.g(r3, r0)
            java.lang.String r3 = "e"
            kotlin.jvm.internal.o.g(r4, r3)
            int r3 = r4.getActionMasked()
            if (r3 == 0) goto L4c
            r0 = 1
            if (r3 == r0) goto L41
            r1 = 2
            if (r3 == r1) goto L1a
            r4 = 3
            if (r3 == r4) goto L41
            goto L58
        L1a:
            boolean r3 = r2.f117902g
            if (r3 != 0) goto L58
            r2.f117902g = r0
            float r3 = r4.getX()
            float r1 = r2.f117900e
            float r3 = r3 - r1
            float r3 = java.lang.Math.abs(r3)
            float r4 = r4.getY()
            float r1 = r2.f117901f
            float r4 = r4 - r1
            float r4 = java.lang.Math.abs(r4)
            int r3 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r3 <= 0) goto L3d
            r2.f117903h = r0
            goto L58
        L3d:
            r2.d()
            goto L58
        L41:
            r3 = 0
            r2.f117900e = r3
            r2.f117901f = r3
            r3 = 0
            r2.f117902g = r3
            r2.f117903h = r3
            goto L58
        L4c:
            float r3 = r4.getX()
            r2.f117900e = r3
            float r3 = r4.getY()
            r2.f117901f = r3
        L58:
            boolean r3 = r2.f117903h
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.profile.widget.u2.b(androidx.recyclerview.widget.RecyclerView, android.view.MotionEvent):boolean");
    }

    public final void d() {
        RecyclerView recyclerView = this.f117904i.f117640m;
        if (recyclerView != null) {
            int childCount = recyclerView.getChildCount();
            for (int i16 = 0; i16 < childCount; i16++) {
                androidx.recyclerview.widget.h3 h3VarV0 = recyclerView.v0(recyclerView.getChildAt(i16));
                if (h3VarV0 instanceof w2) {
                    ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(((w2) h3VarV0).f117919g.getTranslationX(), 0.0f);
                    kotlin.jvm.internal.o.f(valueAnimatorOfFloat, "ofFloat(...)");
                    valueAnimatorOfFloat.setDuration(400L);
                    valueAnimatorOfFloat.addUpdateListener(new t2(this, h3VarV0));
                    valueAnimatorOfFloat.start();
                }
            }
        }
    }

    public final void e(float f16, w2 w2Var) {
        w2Var.f117919g.setTranslationX(Math.max(Math.min(f16, 0.0f), this.f117899d));
    }
}
