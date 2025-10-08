package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class t0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nd3.z f143923d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f143924e;

    public t0(a1 a1Var, nd3.z zVar) {
        this.f143924e = a1Var;
        this.f143923d = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        e eVar = this.f143924e.f143782b;
        nd3.z zVar = this.f143923d;
        if (eVar != null) {
            ((WalletOfflineCoinPurseUI) eVar).P6(0, zVar.f310370f, "", zVar.f310372h);
        }
        com.tencent.mm.plugin.offline.q.a(zVar.f310372h, 20000);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "launchPwdDialog do cancel pay", null);
    }
}
