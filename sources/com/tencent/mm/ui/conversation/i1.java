package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class i1 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f194857d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f194858e;

    public i1(PBool pBool, ProgressDialog progressDialog) {
        this.f194857d = pBool;
        this.f194858e = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        return this.f194857d.value;
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f194858e;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
