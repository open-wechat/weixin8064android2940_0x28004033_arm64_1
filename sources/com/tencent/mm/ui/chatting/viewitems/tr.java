package com.tencent.mm.ui.chatting.viewitems;

import android.app.ProgressDialog;
import android.content.DialogInterface;

/* loaded from: classes7.dex */
public class tr implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q24.e f192745d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ur f192746e;

    public tr(ur urVar, q24.e eVar) {
        this.f192746e = urVar;
        this.f192745d = eVar;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        nt0.n8.e().d(this.f192745d);
        com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
        ur urVar = this.f192746e;
        s1VarE.s(331, urVar.f192837d.f192915f.f193000t);
        wr wrVar = urVar.f192837d.f192915f;
        wrVar.f193000t = null;
        ProgressDialog progressDialog = wrVar.f193001u;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
