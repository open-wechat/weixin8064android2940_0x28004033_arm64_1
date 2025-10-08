package com.tencent.mm.plugin.dbbackup;

import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class m implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f91506d;

    public m(n nVar) {
        this.f91506d = nVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        ql3.f.INSTANCE.idkeyStat(873L, 25L, 1L, false);
        DBRecoveryUI dBRecoveryUI = this.f91506d.f91507d;
        int[] iArr = DBRecoveryUI.f91419r;
        dBRecoveryUI.M6();
    }
}
