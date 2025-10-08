package com.tencent.mm.plugin.appbrand.page;

import android.util.Log;
import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;

/* loaded from: classes8.dex */
public class s2 extends el5.h {

    /* renamed from: a, reason: collision with root package name */
    public int f81981a = -1;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ u2 f81982b;

    public s2(u2 u2Var) {
        this.f81982b = u2Var;
    }

    @Override // el5.e
    public void a(MotionEvent motionEvent) {
        com.tencent.mm.plugin.appbrand.jc jcVarH;
        u2 u2Var = this.f81982b;
        if (u2Var.getContainer() == null || u2Var.getContainer().getRuntime() == null || (jcVarH = h()) == null) {
            return;
        }
        jcVarH.a(motionEvent);
    }

    @Override // el5.e
    public int b(boolean z16) {
        com.tencent.mm.plugin.appbrand.jc jcVarH;
        u2 u2Var = this.f81982b;
        u2Var.setEdgeSize(u2Var.L);
        if (u2Var.getContainer() == null || u2Var.getContainer().getRuntime() == null || (jcVarH = h()) == null) {
            return 0;
        }
        return jcVarH.b(z16);
    }

    @Override // el5.e
    public void c(View view, int i16, int i17) {
        com.tencent.mm.plugin.appbrand.jc jcVarH;
        u2 u2Var = this.f81982b;
        if (u2Var.getContainer() == null || u2Var.getContainer().getRuntime() == null || (jcVarH = h()) == null) {
            return;
        }
        jcVarH.c(view, i16, i17);
    }

    @Override // el5.e
    public void d(int i16, float f16) {
        u2 u2Var = this.f81982b;
        if (u2Var.getContainer() == null || u2Var.getContainer().getCurrentPage() != u2Var) {
            u2Var.setEnableGesture(false);
            return;
        }
        if (u2Var.G.k0("scene_swipe_back", null)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPage", "[onScrollStateChange] navigate back be intercepted", null);
            u2Var.e();
            return;
        }
        g3 container = u2Var.getContainer();
        u2 u2VarT = u2Var.G.t(u2Var);
        if (container == null) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppBrandPage", "onScrollStateChange, null == pageContainer", null);
        } else {
            float f17 = 100.0f * f16;
            int iCeil = (int) Math.ceil(f17);
            qd qdVar = qd.NAVIGATE_BACK;
            if (iCeil == 0 || -1 == this.f81981a) {
                if (u2Var.R) {
                    container.l(qdVar, u2Var, u2VarT);
                } else {
                    container.o(qdVar, u2Var, u2VarT);
                }
            } else if (100 > iCeil) {
                container.n(qdVar, u2Var, u2VarT, f17);
            }
            this.f81981a = iCeil;
        }
        if (i16 != 0) {
            u2Var.R = true;
            u2Var.getClass();
        } else {
            u2Var.R = false;
            this.f81981a = -1;
        }
        if (Float.compare(1.0f, f16) <= 0) {
            if (!u2Var.S[0]) {
                if (u2VarT != null) {
                    View contentView = u2VarT.getContentView();
                    u2Var.getClass();
                    contentView.clearAnimation();
                    contentView.setTranslationX(0.0f);
                }
                u2Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPage", "onSwipeBack %s", Log.getStackTraceString(new Throwable()));
                u2Var.R = true;
                u2Var.post(new t2(u2Var));
                u2Var.S[0] = true;
            }
        } else if (u2VarT != null) {
            u2VarT.H(f16);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPage", "scrollPercent %f", Float.valueOf(f16));
        com.tencent.mm.plugin.appbrand.jc jcVarH = h();
        if (jcVarH != null) {
            jcVarH.d(i16, f16);
        }
    }

    @Override // el5.e
    public void e(int i16) {
        com.tencent.mm.plugin.appbrand.jc jcVarH;
        u2 u2Var = this.f81982b;
        if (u2Var.getContainer() == null || u2Var.getContainer().getRuntime() == null || (jcVarH = h()) == null) {
            return;
        }
        jcVarH.e(i16);
    }

    @Override // el5.e
    public boolean g() {
        com.tencent.mm.plugin.appbrand.jc jcVarH;
        boolean zF;
        u2 u2Var = this.f81982b;
        if (u2Var.getContainer() == null || u2Var.getContainer().getRuntime() == null || (jcVarH = h()) == null || !(zF = jcVarH.f())) {
            return false;
        }
        return zF;
    }

    public final com.tencent.mm.plugin.appbrand.jc h() {
        u2 u2Var = this.f81982b;
        if (u2Var.getContainer().getRuntime().s1()) {
            if (u2Var.getContainer().getRuntime().f70491x0 != null) {
                return u2Var.getContainer().getRuntime().f70491x0;
            }
            return null;
        }
        AppBrandRuntime runtime = u2Var.getContainer().getRuntime();
        if (runtime.s1()) {
            throw new RuntimeException("Stub!");
        }
        if (!(runtime.f70494y0 && !runtime.f70475p1) || u2Var.getContainer().getRuntime().f70491x0 == null) {
            return null;
        }
        return u2Var.getContainer().getRuntime().f70491x0;
    }
}
