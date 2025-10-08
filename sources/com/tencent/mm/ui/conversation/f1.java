package com.tencent.mm.ui.conversation;

import android.app.ProgressDialog;
import com.tencent.mm.pointers.PBool;

/* loaded from: classes7.dex */
public class f1 implements nt0.n9 {

    /* renamed from: d */
    public final /* synthetic */ PBool f194769d;

    /* renamed from: e */
    public final /* synthetic */ ProgressDialog f194770e;

    /* renamed from: f */
    public final /* synthetic */ String f194771f;

    public f1(PBool pBool, ProgressDialog progressDialog, String str) {
        this.f194769d = pBool;
        this.f194770e = progressDialog;
        this.f194771f = str;
    }

    @Override // nt0.n9
    public boolean a() {
        ProgressDialog progressDialog;
        return this.f194769d.value || (progressDialog = this.f194770e) == null || !progressDialog.isShowing();
    }

    @Override // nt0.n9
    public void c() {
        com.tencent.mm.storage.o3 o3Var = (com.tencent.mm.storage.o3) nt0.n8.b().r();
        String str = this.f194771f;
        com.tencent.mm.storage.d3 d3VarN = o3Var.n(str, true);
        d3VarN.setType(d3VarN.getType() & (-3));
        if (d3VarN.u2()) {
            nt0.b2.y0(d3VarN.h1(), false, true);
        } else {
            ((com.tencent.mm.storage.o3) nt0.n8.b().r()).o0(str, d3VarN);
        }
        u1.e(str);
        com.tencent.mm.modelgetchatroommsg.f.d().b(str);
        ProgressDialog progressDialog = this.f194770e;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
    }
}
