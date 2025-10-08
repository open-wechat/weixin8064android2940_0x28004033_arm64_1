package com.tencent.mm.plugin.ball.ui;

import android.os.Vibrator;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import com.tencent.mm.plugin.ball.service.r4;
import com.tencent.mm.plugin.ball.view.FloatIndicatorView;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class s0 implements wh1.u {

    /* renamed from: a */
    public final /* synthetic */ u0 f87937a;

    public s0(u0 u0Var) {
        this.f87937a = u0Var;
    }

    @Override // wh1.u
    public void a(MotionEvent motionEvent) {
        boolean z16;
        u0 u0Var = this.f87937a;
        boolean z17 = u0Var.f87948h;
        if (u0Var.f87949i) {
            u0Var.f87948h = ji1.a0.a(u0Var.f87943c, (int) motionEvent.getRawX(), (int) motionEvent.getRawY());
        } else {
            u0Var.f87948h = false;
        }
        if (!u0Var.f87949i || (z16 = u0Var.f87948h) == z17) {
            return;
        }
        if (z16) {
            FrameLayout.LayoutParams layoutParams = u0Var.f87946f;
            layoutParams.bottomMargin = u0Var.f87945e;
            layoutParams.rightMargin = u0Var.f87944d;
            u0Var.f87943c.setLayoutParams(layoutParams);
            m2.j("MicroMsg.FloatIndicatorController", "onDispatchTouchEvent layoutParams, right:%s, bottom:%s", Integer.valueOf(u0Var.f87946f.rightMargin), Integer.valueOf(u0Var.f87946f.bottomMargin));
            u0Var.f87952l = motionEvent.getRawX();
        }
        FloatIndicatorView floatIndicatorView = u0Var.f87943c;
        if (!u0Var.f87948h) {
            if (floatIndicatorView.f88163h.isRunning()) {
                floatIndicatorView.f88163h.cancel();
            }
            if (floatIndicatorView.f88162g.isRunning()) {
                return;
            }
            floatIndicatorView.f88162g.start();
            return;
        }
        Vibrator vibrator = floatIndicatorView.f88161f;
        if (vibrator != null) {
            if (floatIndicatorView.f88165m) {
                vibrator.vibrate(new long[]{0, 10, 100, 10}, -1);
            } else {
                vibrator.vibrate(10L);
            }
        }
        if (floatIndicatorView.f88162g.isRunning()) {
            floatIndicatorView.f88162g.cancel();
        }
        if (floatIndicatorView.f88163h.isRunning()) {
            return;
        }
        floatIndicatorView.f88163h.start();
    }

    @Override // wh1.u
    public void c(int i16, int i17) {
    }

    @Override // wh1.u
    public boolean d(MotionEvent motionEvent) {
        return false;
    }

    @Override // wh1.u
    public int e() {
        return 0;
    }

    @Override // wh1.u
    public boolean enableSwipeBack() {
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:63:0x004b  */
    @Override // wh1.u
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void f(float r10) {
        /*
            r9 = this;
            java.lang.Float r0 = java.lang.Float.valueOf(r10)
            java.lang.Object[] r0 = new java.lang.Object[]{r0}
            java.lang.String r1 = "MicroMsg.FloatIndicatorController"
            java.lang.String r2 = "onPositionChange, scrollPercent:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r0)
            com.tencent.mm.plugin.ball.ui.u0 r0 = r9.f87937a
            boolean r1 = r0.f87950j
            if (r1 == 0) goto L16
            return
        L16:
            long r1 = r0.f87951k
            r3 = 0
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 >= 0) goto L26
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r1 = java.lang.System.currentTimeMillis()
            r0.f87951k = r1
        L26:
            boolean r1 = r0.f87948h
            r2 = 1
            r3 = 0
            r4 = 1036831949(0x3dcccccd, float:0.1)
            if (r1 != 0) goto L3a
            int r1 = (r10 > r4 ? 1 : (r10 == r4 ? 0 : -1))
            if (r1 < 0) goto L4b
            r1 = 1063675494(0x3f666666, float:0.9)
            int r1 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r1 >= 0) goto L4b
        L3a:
            boolean r1 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r5 = java.lang.System.currentTimeMillis()
            long r7 = r0.f87951k
            long r5 = r5 - r7
            r7 = 200(0xc8, double:9.9E-322)
            int r1 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r1 <= 0) goto L4b
            r1 = r2
            goto L4c
        L4b:
            r1 = r3
        L4c:
            if (r1 == 0) goto Lab
            boolean r1 = r0.f87949i
            if (r1 != 0) goto L55
            r0.d()
        L55:
            boolean r1 = r0.f87948h
            if (r1 != 0) goto L9c
            float r10 = r10 - r4
            r1 = 1050253722(0x3e99999a, float:0.3)
            float r10 = r10 / r1
            r1 = 0
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 >= 0) goto L64
            r10 = r1
        L64:
            r1 = 1065353216(0x3f800000, float:1.0)
            int r4 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r4 <= 0) goto L6b
            r10 = r1
        L6b:
            int r1 = ji1.c0.f280166r
            float r4 = (float) r1
            float r10 = r10 * r4
            int r10 = (int) r10
            boolean r4 = r0.f87947g
            if (r4 == 0) goto L81
            int r4 = -r1
            int r4 = r4 + r10
            r0.f87945e = r4
            int r4 = r0.a()
            int r4 = r4 - r1
            int r4 = r4 + r10
            r0.f87944d = r4
            goto L8d
        L81:
            int r4 = -r1
            int r4 = r4 + r10
            r0.f87944d = r4
            int r4 = r0.a()
            int r4 = r4 - r1
            int r4 = r4 + r10
            r0.f87945e = r4
        L8d:
            android.widget.FrameLayout$LayoutParams r10 = r0.f87946f
            int r1 = r0.f87945e
            r10.bottomMargin = r1
            int r1 = r0.f87944d
            r10.rightMargin = r1
            com.tencent.mm.plugin.ball.view.FloatIndicatorView r1 = r0.f87943c
            r1.setLayoutParams(r10)
        L9c:
            boolean r10 = r0.f87949i
            if (r10 == 0) goto La1
            goto Lae
        La1:
            com.tencent.mm.plugin.ball.view.FloatIndicatorView r10 = r0.f87943c
            if (r10 == 0) goto Lae
            r10.setVisibility(r3)
            r0.f87949i = r2
            goto Lae
        Lab:
            r0.b()
        Lae:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.ball.ui.s0.f(float):void");
    }

    @Override // wh1.u
    public boolean g() {
        return false;
    }

    @Override // wh1.u
    public int h(boolean z16) {
        Boolean boolValueOf = Boolean.valueOf(z16);
        u0 u0Var = this.f87937a;
        m2.j("MicroMsg.FloatIndicatorController", "onSwipeReleased, willSwipeBack:%s, isIndicatorHit:%s", boolValueOf, Boolean.valueOf(u0Var.f87948h));
        u0Var.f87951k = -1L;
        u0Var.f87950j = z16;
        if (!z16) {
            u0Var.b();
            u0Var.f87948h = false;
            return 1;
        }
        if (!u0Var.f87948h) {
            return 1;
        }
        u0Var.b();
        u0Var.f87948h = false;
        m2.j("MicroMsg.FloatIndicatorController", "onSwipeReleased, swipe to float ball", null);
        int iA = ((r4) u0Var.f87942b).a(u0Var.f87952l);
        if (iA != 2) {
            return iA;
        }
        u0Var.f87950j = false;
        return 2;
    }
}
