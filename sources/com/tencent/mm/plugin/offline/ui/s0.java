package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class s0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nd3.z f143913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a1 f143914e;

    public s0(a1 a1Var, nd3.z zVar) {
        this.f143914e = a1Var;
        this.f143913d = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        e eVar = this.f143914e.f143782b;
        if (eVar != null) {
            nd3.z zVar = this.f143913d;
            ((WalletOfflineCoinPurseUI) eVar).P6(1, zVar.f310370f, "", zVar.f310372h);
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "launchPwdDialog do pay", null);
    }
}
