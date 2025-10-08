package com.tencent.mm.plugin.offline.ui;

import android.app.Activity;
import android.content.DialogInterface;

/* loaded from: classes4.dex */
public class b0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Activity f143790d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f143791e;

    public b0(Activity activity, String str) {
        this.f143790d = activity;
        this.f143791e = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.wallet_core.ui.r1.Y(this.f143790d, this.f143791e, true);
        com.tencent.mm.wallet_core.ui.r1.s0(3, 1);
        dialogInterface.dismiss();
    }
}
