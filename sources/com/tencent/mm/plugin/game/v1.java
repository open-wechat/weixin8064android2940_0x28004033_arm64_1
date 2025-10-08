package com.tencent.mm.plugin.game;

import android.content.Context;
import android.content.IntentFilter;
import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedHashSet;
import java.util.Locale;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Result;
import kotlin.ResultKt;

@cv4.b
/* loaded from: classes9.dex */
public class v1 extends bv4.w {
    @Override // bv4.w
    public void onAccountInitialized(Context context) {
        oh5.f0 f0Var;
        com.tencent.mm.modelbase.s1 s1Var;
        com.tencent.mm.network.s sVar;
        super.onAccountInitialized(context);
        m2.j("MicroMsg.PluginGame", "onAccountInitialized", null);
        sv2.i iVar = n0.E;
        pv2.i iVar2 = pv2.i.f331122a;
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        try {
            Result.Companion companion = Result.INSTANCE;
            rg0.y yVarN = rg0.j1.n();
            if (yVarN == null || (s1Var = yVarN.f345592b) == null || (sVar = s1Var.f66669d) == null) {
                f0Var = null;
            } else {
                sVar.addMMNetCommonCallback(pv2.i.f331123b);
                f0Var = f0Var2;
            }
            Result.m311constructorimpl(f0Var);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        try {
            rg0.y yVarN2 = rg0.j1.n();
            if (yVarN2 != null) {
                yVarN2.a(pv2.i.f331124c);
            } else {
                f0Var2 = null;
            }
            Result.m311constructorimpl(f0Var2);
        } catch (Throwable th7) {
            Result.Companion companion3 = Result.INSTANCE;
            Result.m311constructorimpl(ResultKt.createFailure(th7));
        }
        try {
            if (com.tencent.mm.plugin.game.model.silent_download.s.f132022d == null) {
                com.tencent.mm.plugin.game.model.silent_download.s.f132022d = new com.tencent.mm.plugin.game.model.silent_download.r(null);
            }
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.wifi.STATE_CHANGE");
            intentFilter.addAction("android.net.wifi.WIFI_STATE_CHANGED");
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            a3.f181960a.registerReceiver(com.tencent.mm.plugin.game.model.silent_download.s.f132022d, intentFilter);
        } catch (Exception e16) {
            m2.j("MicroMsg.GameSilentDownloadListener", "registerNetChange err:%s", e16.getMessage());
        }
        try {
            if (com.tencent.mm.plugin.game.model.silent_download.s.f132023e == null) {
                com.tencent.mm.plugin.game.model.silent_download.s.f132023e = new com.tencent.mm.plugin.game.model.silent_download.p(null);
            }
            IntentFilter intentFilter2 = new IntentFilter();
            intentFilter2.addAction("android.intent.action.BATTERY_OKAY");
            intentFilter2.addAction("android.intent.action.BATTERY_LOW");
            a3.f181960a.registerReceiver(com.tencent.mm.plugin.game.model.silent_download.s.f132023e, intentFilter2);
        } catch (Exception e17) {
            m2.j("MicroMsg.GameSilentDownloadListener", "registerBatteryChange err:%s", e17.getMessage());
        }
        com.tencent.mm.plugin.game.model.silent_download.s.f132025g.alive();
        n0.G.alive();
        e80.s0 s0Var = (e80.s0) bv4.n0.c(e80.s0.class);
        sv2.i iVar3 = n0.E;
        ((d80.c) s0Var).getClass();
        xh3.e eVar = xh3.e.f423829a;
        SparseArray sparseArray = xh3.e.f423830b;
        Set linkedHashSet = (Set) sparseArray.get(5);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            sparseArray.put(5, linkedHashSet);
        }
        linkedHashSet.add(iVar3);
        ((rd5.t0) rd5.t0.f344539d).j(new x1(this), 500L);
        vu2.c.b().a("game_resource_check", new w1(this));
        ((rd5.t0) rd5.t0.f344539d).j(new v1$$a(), 1000L);
    }

    @Override // bv4.w
    public void onAccountReleased(Context context) {
        super.onAccountReleased(context);
        m2.j("MicroMsg.PluginGame", "onAccountRelease", null);
        if (aw2.f.f10093b == null) {
            return;
        }
        synchronized (aw2.f.f10094c) {
            if (aw2.f.f10093b != null) {
                ((ConcurrentHashMap) f65.i.f226151a).remove("SubCoreGameCenter#WorkThread".toUpperCase(Locale.ENGLISH));
                aw2.f.f10093b.quit();
                aw2.f.f10093b = null;
            }
        }
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        super.onCreate(context);
        if (a3.v()) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(939L, 1L, 1L);
        }
    }
}
