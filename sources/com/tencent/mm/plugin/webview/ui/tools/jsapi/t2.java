package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import android.content.Context;
import android.content.Intent;
import com.google.android.gms.common.Scopes;
import com.tencent.mm.R;
import java.util.HashMap;

/* loaded from: classes.dex */
public class t2 implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Intent f175298d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f175299e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y0 f175300f;

    public t2(y0 y0Var, Intent intent, String str) {
        this.f175300f = y0Var;
        this.f175298d = intent;
        this.f175299e = str;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        y0 y0Var = this.f175300f;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null && progressDialog.isShowing()) {
            y0Var.f175435g.dismiss();
            y0Var.f175435g = null;
        }
        rg0.j1.d().s(1177, this);
        if (i16 != 0 || i17 != 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MsgHandler", "mmOnActivityResult, MMFunc_Biz_Jsapi_Getuseropendid fail", null);
            y0Var.j5(y0Var.f175433e, "sendSingleAppMessage:fail", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "mmOnActivityResult, MMFunc_Biz_Jsapi_Getuseropendid success", null);
        com.tencent.mm.plugin.webview.model.i1 i1Var = (com.tencent.mm.plugin.webview.model.i1) n1Var;
        HashMap map = new HashMap();
        map.put(Scopes.OPEN_ID, i1Var.f172907f);
        map.put("headImgUrl", i1Var.f172909h);
        map.put("nickName", i1Var.f172910i);
        String str2 = (String) y0Var.f175433e.f247333a.get("img_url");
        String str3 = (String) y0Var.f175433e.f247333a.get("src_username");
        String str4 = (String) y0Var.f175433e.f247333a.get("src_displayname");
        Intent intent = this.f175298d;
        this.f175300f.R5(null, "", this.f175299e, str2, str3, str4, intent != null ? intent.getStringExtra("custom_send_text") : null, null);
        Context context = y0Var.f175432d;
        if (context != null) {
            tw4.e1.S(context, js4.m.a(context).getString(R.string.f46532yi));
        }
        y0Var.j5(y0Var.f175433e, "sendSingleAppMessage:ok", map);
    }
}
