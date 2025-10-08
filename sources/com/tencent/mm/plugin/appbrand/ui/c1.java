package com.tencent.mm.plugin.appbrand.ui;

import com.tencent.luggage.sdk.config.AppBrandInitConfigLU;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;

/* loaded from: classes8.dex */
public final class c1 extends ge.g {
    public static final b1 Companion = new b1(null);
    private static final ue.s forceCenterInside$delegate;
    private static final ue.s forceNotCenterInside$delegate;
    private static Boolean mayDisableInHuaWeiDevices;
    private final nb1.g base;

    static {
        Boolean bool = Boolean.FALSE;
        forceCenterInside$delegate = new ue.s(bool);
        forceNotCenterInside$delegate = new ue.s(bool);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(AppBrandRuntime rt5, nb1.n activityOrientationHandler, nb1.g base) {
        super(rt5, activityOrientationHandler, false, 4, null);
        kotlin.jvm.internal.o.g(rt5, "rt");
        kotlin.jvm.internal.o.g(activityOrientationHandler, "activityOrientationHandler");
        kotlin.jvm.internal.o.g(base, "base");
        this.base = base;
    }

    private final boolean enableForGame() {
        return ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_enable_center_inside_for_mini_game, 0) == 1;
    }

    public static final boolean isBlackListing() {
        return Companion.c();
    }

    @Override // ge.g
    public int getBackgroundColor() {
        return AppBrandRuntimeWCAccessible.b(getInitConfig()) ? R.color.f5 : R.color.d;
    }

    @Override // ge.g, nb1.p
    public nb1.f getStatusBar() {
        return this.base.getStatusBar();
    }

    @Override // ge.g, nb1.p
    public boolean shouldInLargeScreenCompatMode() {
        b1 b1Var = Companion;
        if (b1Var.a()) {
            return true;
        }
        if (getRt().t0()) {
            return false;
        }
        if (getInitConfig() != null) {
            AppBrandInitConfigLU initConfig = getInitConfig();
            kotlin.jvm.internal.o.d(initConfig);
            if (((AppBrandInitConfigWC) initConfig).U1 || (AppBrandRuntimeWCAccessible.b(getInitConfig()) && !enableForGame())) {
                return false;
            }
        }
        if (getResizable() || b1Var.c()) {
            return false;
        }
        ue.z zVar = ue.y.f372556b;
        if (zVar != null ? zVar.e() : false) {
            return true;
        }
        return super.shouldInLargeScreenCompatMode();
    }
}
