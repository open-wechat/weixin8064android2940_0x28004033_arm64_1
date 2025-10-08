package com.tencent.mm.ui.brandservice;

import android.app.ProgressDialog;
import nt0.n9;

/* loaded from: classes7.dex */
public class e implements n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f186428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ BrandServiceNotifyUI f186429e;

    public e(BrandServiceNotifyUI brandServiceNotifyUI, ProgressDialog progressDialog) {
        this.f186429e = brandServiceNotifyUI;
        this.f186428d = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f186429e.f186420v;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f186428d;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
