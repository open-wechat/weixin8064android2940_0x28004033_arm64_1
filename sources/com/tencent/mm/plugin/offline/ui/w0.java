package com.tencent.mm.plugin.offline.ui;

import com.tencent.mm.plugin.wallet_core.ui.k8;

/* loaded from: classes10.dex */
public class w0 implements k8 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ nd3.z f143943a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ a1 f143944b;

    public w0(a1 a1Var, nd3.z zVar) {
        this.f143944b = a1Var;
        this.f143943a = zVar;
    }

    public void a() {
        e eVar = this.f143944b.f143782b;
        nd3.z zVar = this.f143943a;
        if (eVar != null) {
            ((WalletOfflineCoinPurseUI) eVar).P6(0, zVar.f310370f, "", zVar.f310372h);
        }
        com.tencent.mm.plugin.offline.q.a(zVar.f310372h, 20000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "launchPwdDialog do cancel pay", null);
    }
}
