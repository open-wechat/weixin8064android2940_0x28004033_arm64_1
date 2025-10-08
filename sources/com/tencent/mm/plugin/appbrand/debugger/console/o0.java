package com.tencent.mm.plugin.appbrand.debugger.console;

import android.view.View;
import android.view.WindowManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class o0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final o0 f73278d = new o0();

    public o0() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        m2.j("MicroMsg.AppBrand.FloatConsolePrinter", "onClick#controlFloatWindow", null);
        if (r0.f73283a) {
            d0 d0Var = r0.f73285c;
            m2.j("MicroMsg.AppBrand.ConsolePrintPanelFloatWindow", "show, isShown: " + d0Var.f73235g, null);
            if (!d0Var.f73235g) {
                try {
                    WindowManager windowManager = (WindowManager) ((oh5.n) d0Var.f73231c).getValue();
                    if (windowManager != null) {
                        windowManager.addView((View) ((oh5.n) d0Var.f73233e).getValue(), (WindowManager.LayoutParams) ((oh5.n) d0Var.f73234f).getValue());
                        ((v) ((oh5.n) d0Var.f73232d).getValue()).b();
                        d0Var.f73235g = true;
                    }
                } catch (Exception e16) {
                    m2.s("MicroMsg.AppBrand.ConsolePrintPanelFloatWindow", "show, addView fail since " + e16, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
