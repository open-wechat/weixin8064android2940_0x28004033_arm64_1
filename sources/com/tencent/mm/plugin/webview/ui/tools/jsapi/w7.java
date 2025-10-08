package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import android.content.Intent;
import com.tencent.mm.ui.MMActivity;
import wq4.f65;
import wq4.j23;

/* loaded from: classes.dex */
public class w7 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175393d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y0 f175394e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175395f;

    public w7(y0 y0Var, gj4.y2 y2Var, y0 y0Var2) {
        this.f175395f = y0Var;
        this.f175393d = y2Var;
        this.f175394e = y0Var2;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        j23 j23Var;
        f65 f65Var;
        com.tencent.mm.protobuf.f fVar;
        y0 y0Var = this.f175395f;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null && progressDialog.isShowing()) {
            y0Var.f175435g.dismiss();
            y0Var.f175435g = null;
        }
        rg0.j1.d().s(1393, this);
        int i18 = -1;
        String str2 = "selectEnterpriseContact:fail";
        if (i16 == 0 && i17 == 0) {
            com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.plugin.webview.model.z0) n1Var).f173160e;
            j23Var = (oVar == null || (fVar = oVar.f66621b.f66604a) == null) ? null : (j23) fVar;
            if (j23Var != null && (f65Var = j23Var.f402048d) != null) {
                i18 = f65Var.f398833d;
                String str3 = f65Var.f398834e;
                if (str3 != null && str3.length() > 0) {
                    str2 = j23Var.f402048d.f398834e;
                }
            }
        } else {
            j23Var = null;
        }
        if (i18 != 0) {
            y0Var.j5(this.f175393d, str2, null);
            return;
        }
        String str4 = j23Var.f402049e;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str4);
        intent.putExtra("useJs", true);
        ((MMActivity) y0Var.f175432d).mmSetOnActivityResultCallback(this.f175394e);
        oq4.l.n(y0Var.f175432d, "webview", ".ui.tools.WebViewUI", intent, 53);
    }
}
