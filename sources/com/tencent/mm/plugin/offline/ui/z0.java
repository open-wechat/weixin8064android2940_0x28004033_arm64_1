package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class z0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f143961d;

    public z0(a1 a1Var) {
        this.f143961d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        mq4.z.b(this.f143961d.f143781a, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "do startBindBankcard", null);
    }
}
