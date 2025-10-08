package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;
import android.content.res.Resources;

/* loaded from: classes10.dex */
public class j0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f143840d;

    public j0(a1 a1Var) {
        this.f143840d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws Resources.NotFoundException {
        ((WalletOfflineCoinPurseUI) this.f143840d.f143782b).a7(false);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "do changeBankcard", null);
    }
}
