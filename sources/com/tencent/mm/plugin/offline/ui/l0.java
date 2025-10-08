package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import android.content.DialogInterface;
import com.tencent.mm.R;

/* loaded from: classes10.dex */
public class l0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ a1 f143857d;

    public l0(a1 a1Var) {
        this.f143857d = a1Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        Activity activity = this.f143857d.f143781a;
        pd3.l.y(activity, "freeze", activity.getString(R.string.l1r), 0, -1);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.OfflineLogicMgr", "doFreezeOffline", null);
    }
}
