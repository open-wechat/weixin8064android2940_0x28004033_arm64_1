package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import com.google.android.gms.measurement.AppMeasurement;
import java.util.HashMap;
import wq4.pr3;

/* loaded from: classes.dex */
public class o2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175194d;

    public o2(y0 y0Var) {
        this.f175194d = y0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        y0 y0Var = this.f175194d;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null && progressDialog.isShowing()) {
            y0Var.f175435g.dismiss();
            y0Var.f175435g = null;
        }
        rg0.j1.d().s(1566, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "mmOnActivityResult, MMFunc_Cgi_PayIBGGetUserOpenId fail", null);
            y0Var.j5(y0Var.f175433e, "selectSingleContact:fail", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "mmOnActivityResult, MMFunc_Cgi_PayIBGGetUserOpenId success", null);
        com.tencent.mm.modelbase.o oVar = ((com.tencent.mm.plugin.webview.model.c1) n1Var).f172764e;
        pr3 pr3Var = oVar == null ? null : (pr3) oVar.f66621b.f66604a;
        if (pr3Var == null) {
            y0Var.j5(y0Var.f175433e, "selectSingleContact:fail", null);
            return;
        }
        Object obj = y0Var.f175433e.f247333a.get("result_sign_type");
        int iO = obj != null ? com.tencent.mm.sdk.platformtools.x8.O((String) obj, 0) : 0;
        HashMap map = new HashMap();
        map.put("package", pr3Var.f407583g);
        map.put("sign", pr3Var.f407584h);
        if (iO == 1) {
            map.put("signType", pr3Var.f407585i);
        }
        map.put(AppMeasurement.Param.TIMESTAMP, pr3Var.f407582f);
        map.put("noncestr", pr3Var.f407581e);
        y0Var.j5(y0Var.f175433e, "selectSingleContact:ok", map);
    }
}
