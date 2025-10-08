package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes10.dex */
public class g0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f143822d;

    public g0(Activity activity) {
        this.f143822d = activity;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Activity activity = this.f143822d;
        if (activity instanceof WalletOfflineCoinPurseUI) {
            ((WalletOfflineCoinPurseUI) activity).f143726o2 = false;
        }
        dialogInterface.dismiss();
    }
}
