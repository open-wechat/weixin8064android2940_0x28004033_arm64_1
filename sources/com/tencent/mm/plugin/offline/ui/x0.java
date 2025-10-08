package com.tencent.mm.plugin.offline.ui;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class x0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f143952d;

    public x0(a1 a1Var) {
        this.f143952d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        mq4.z.b(this.f143952d.f143781a, 0);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "do startBindBankcard", null);
    }
}
