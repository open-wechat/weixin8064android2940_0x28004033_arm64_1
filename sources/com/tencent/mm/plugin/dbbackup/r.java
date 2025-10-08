package com.tencent.mm.plugin.dbbackup;

import android.content.DialogInterface;
import com.tencent.mm.ui.nb;
import com.tencent.wcdb.database.SQLiteCipherSpec;

/* loaded from: classes10.dex */
public class r implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DBRecoveryUI f91512d;

    public r(DBRecoveryUI dBRecoveryUI) {
        this.f91512d = dBRecoveryUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f91512d.finish();
        SQLiteCipherSpec sQLiteCipherSpec = e0.f91480m;
        nb.h(true);
    }
}
