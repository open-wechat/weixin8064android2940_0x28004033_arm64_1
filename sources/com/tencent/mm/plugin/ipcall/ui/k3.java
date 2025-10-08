package com.tencent.mm.plugin.ipcall.ui;

import android.content.DialogInterface;
import android.content.Intent;

/* loaded from: classes3.dex */
public class k3 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f134414d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ IPCallRechargeUI f134415e;

    public k3(IPCallRechargeUI iPCallRechargeUI, String str) {
        this.f134415e = iPCallRechargeUI;
        this.f134414d = str;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(257L, 3L, 1L, true);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f134414d);
        intent.putExtra("showShare", false);
        oq4.l.j(this.f134415e, "webview", ".ui.tools.WebViewUI", intent, null);
    }
}
