package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import java.util.HashMap;

/* loaded from: classes.dex */
public class q2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175222d;

    public q2(y0 y0Var) {
        this.f175222d = y0Var;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        y0 y0Var = this.f175222d;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null && progressDialog.isShowing()) {
            y0Var.f175435g.dismiss();
            y0Var.f175435g = null;
        }
        rg0.j1.d().s(1177, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "mmOnActivityResult, MMFunc_Biz_Jsapi_Getuseropendid fail", null);
            y0Var.j5(y0Var.f175433e, "selectSingleContact:fail", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "mmOnActivityResult, MMFunc_Biz_Jsapi_Getuseropendid success", null);
        com.tencent.mm.plugin.webview.model.i1 i1Var = (com.tencent.mm.plugin.webview.model.i1) n1Var;
        HashMap map = new HashMap();
        map.put("package", i1Var.f172907f);
        map.put("sign", i1Var.f172908g);
        map.put("headImgUrl", i1Var.f172909h);
        map.put("nickName", i1Var.f172910i);
        map.put("friendRelation", Integer.valueOf(i1Var.f172911m));
        y0Var.j5(y0Var.f175433e, "selectSingleContact:ok", map);
    }
}
