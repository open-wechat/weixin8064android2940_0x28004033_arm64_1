package com.tencent.mm.plugin.webwx.ui;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import nt0.n8;

/* loaded from: classes3.dex */
public class a implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ wk4.n0 f177799d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ExtDeviceWXLoginUI f177800e;

    public a(ExtDeviceWXLoginUI extDeviceWXLoginUI, wk4.n0 n0Var) {
        this.f177800e = extDeviceWXLoginUI;
        this.f177799d = n0Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        n8.e().d(this.f177799d);
        ProgressDialog progressDialog = this.f177800e.f177776n;
        if (progressDialog != null) {
            progressDialog.cancel();
        }
    }
}
