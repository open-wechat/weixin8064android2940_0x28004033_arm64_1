package com.tencent.mm.app;

import android.os.Looper;
import android.os.Message;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.HomeUI;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.conversation.MainUI;
import java.util.HashMap;

/* loaded from: classes9.dex */
public class t4 extends com.tencent.mm.sdk.platformtools.q3 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u4 f51186a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(u4 u4Var, Looper looper) {
        super(looper);
        this.f51186a = u4Var;
    }

    @Override // com.tencent.mm.sdk.platformtools.q3
    public void handleMessage(Message message) {
        int i16 = message.what;
        if (i16 != -1999) {
            if (i16 == -2999) {
                u4 u4Var = this.f51186a;
                if (u4Var.f51213a) {
                    return;
                }
                u4Var.getClass();
                LauncherUI launcherUI = LauncherUI.getInstance();
                if (launcherUI != null) {
                    HashMap map = launcherUI.V6().f185362o;
                    if (map.containsKey(0)) {
                        ((com.tencent.mm.ui.p7) map.get(0)).w();
                    }
                }
                if (rg0.j1.b().m()) {
                    if (tt0.b.f366917g == null) {
                        synchronized (tt0.b.class) {
                            if (tt0.b.f366917g == null) {
                                tt0.b.f366917g = new tt0.b();
                            }
                        }
                    }
                    tt0.b bVar = tt0.b.f366917g;
                    bVar.getClass();
                    rg0.j1.e().j(new tt0.a(bVar));
                }
                System.gc();
                return;
            }
            return;
        }
        u4 u4Var2 = this.f51186a;
        if (u4Var2.f51213a) {
            return;
        }
        u4Var2.getClass();
        LauncherUI launcherUI2 = LauncherUI.getInstance();
        if (launcherUI2 != null && launcherUI2.f185238p) {
            launcherUI2.V6().o("tab_main");
            HomeUI homeUI = launcherUI2.getHomeUI();
            if (homeUI.f185152a) {
                homeUI.f185153b = true;
            }
            cw3.g0 g0VarD = cw3.q0.d();
            if (g0VarD != null) {
                com.tencent.mm.plugin.sns.model.i1 i1Var = (com.tencent.mm.plugin.sns.model.i1) g0VarD;
                SnsMethodCalculate.markStartTimeMs("releaseCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
                i1Var.g();
                i1Var.f154496n = 0L;
                i1Var.f154497o = 0L;
                i1Var.f154489g.clear();
                i1Var.f154490h = false;
                SnsMethodCalculate.markEndTimeMs("releaseCache", "com.tencent.mm.plugin.sns.model.LazyerImageLoader2");
            }
            for (androidx.lifecycle.m1 m1Var : launcherUI2.V6().f185362o.values()) {
                if (!(m1Var instanceof MainUI)) {
                    ((com.tencent.mm.ui.p7) m1Var).w();
                }
            }
        }
        System.gc();
    }
}
