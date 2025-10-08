package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class e1 implements nt0.n9 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PBool f194753d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ProgressDialog f194754e;

    public e1(PBool pBool, ProgressDialog progressDialog) {
        this.f194753d = pBool;
        this.f194754e = progressDialog;
    }

    @Override // nt0.n9
    public boolean a() {
        ProgressDialog progressDialog;
        PBool pBool = this.f194753d;
        return (pBool != null && pBool.value) || !((progressDialog = this.f194754e) == null || progressDialog.isShowing());
    }

    @Override // nt0.n9
    public void c() {
        ProgressDialog progressDialog = this.f194754e;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
