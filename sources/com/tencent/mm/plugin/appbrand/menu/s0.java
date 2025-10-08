package com.tencent.mm.plugin.appbrand.menu;

import android.app.Activity;
import android.content.Context;
import com.huawei.easygo.sdk.EasyGo;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.page.p5;
import com.tencent.mm.plugin.appbrand.ui.AppBrandUI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.ui;
import com.tencent.mm.ui.vd;
import java.util.concurrent.atomic.AtomicBoolean;
import tw4.g4;

/* loaded from: classes6.dex */
public class s0 extends ba1.a {

    /* renamed from: c */
    public static Boolean f81026c;

    /* renamed from: b */
    public EasyGo f81027b;

    public s0() {
        super(2);
        this.f81027b = null;
    }

    @Override // ba1.a
    public void a(Context context, p5 p5Var, g4 g4Var, String str) {
        h7 h7Var = (h7) p5Var;
        if (f81026c == null) {
            try {
                if (x8.O(qy1.d.g().j("clicfg_fold_appbrand_split_screen", "1", false, true), 1) > 0) {
                    m2.j("MicroMsg.MenuDelegate_splitScreen", "isOpenSplitScreen!!", null);
                    f81026c = Boolean.TRUE;
                } else {
                    f81026c = Boolean.FALSE;
                }
            } catch (Exception e16) {
                m2.n("MicroMsg.MenuDelegate_splitScreen", e16, "isOpenSplitScreen", new Object[0]);
                f81026c = Boolean.FALSE;
            }
        }
        if (f81026c.booleanValue()) {
            if (this.f81027b == null) {
                Context applicationContext = context.getApplicationContext();
                if (applicationContext == null) {
                    applicationContext = context;
                }
                this.f81027b = new EasyGo(applicationContext);
            }
            this.f81027b.init(new String[]{"magicwindow"});
            if (h7Var.T1().a0().k()) {
                return;
            }
            if (oj.N(h7Var.L0().getTaskId()) || oj.t0()) {
                boolean zS0 = oj.s0();
                int i16 = this.f13712a;
                if (zS0 && oj.N(h7Var.L0().getTaskId())) {
                    if (oj.z(h7Var.L0().getTaskId())) {
                        g4Var.g(i16, context.getString(R.string.b9c), R.raw.icons_outlined_merge);
                    } else {
                        g4Var.g(i16, context.getString(R.string.jjg), R.raw.icons_outlined_sperated);
                    }
                }
                if (oj.t0() && oj.y()) {
                    if (ui.b(h7Var.L0())) {
                        g4Var.g(i16, context.getString(R.string.b9c), R.raw.icons_outlined_merge);
                    } else {
                        g4Var.g(i16, context.getString(R.string.jjg), R.raw.icons_outlined_sperated);
                    }
                }
            }
        }
    }

    @Override // ba1.a
    public void c(Context context, p5 p5Var, String str, t0 t0Var) {
        Activity activityL0 = ((h7) p5Var).L0();
        if (activityL0 == null) {
            return;
        }
        vd.f(activityL0.getTaskId(), null);
        if ((activityL0 instanceof AppBrandUI) && oj.t0()) {
            AppBrandUI appBrandUI = (AppBrandUI) activityL0;
            appBrandUI.A = true;
            AtomicBoolean atomicBoolean = com.tencent.mm.plugin.appbrand.app.l0.f70817h;
            m2.j("MicroMsg.AppBrandProcessSuicideLogic", "markActivityRecreateByConfigurationChanged %s", appBrandUI);
            com.tencent.mm.plugin.appbrand.app.l0.f70818i.f70820e.set(true);
        }
        ui.f(activityL0, false);
    }
}
