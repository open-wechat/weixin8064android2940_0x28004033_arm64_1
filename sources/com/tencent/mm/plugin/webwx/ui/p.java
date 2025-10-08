package com.tencent.mm.plugin.webwx.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import com.tencent.mm.modelsimple.n1;
import nt0.n8;

/* loaded from: classes7.dex */
public final class p implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n1 f177863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ LoginDeviceListUI f177864e;

    public p(n1 n1Var, LoginDeviceListUI loginDeviceListUI) {
        this.f177863d = n1Var;
        this.f177864e = loginDeviceListUI;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public final void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f177863d);
        ProgressDialog progressDialog = this.f177864e.f177793h;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
    }
}
