package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import java.util.HashMap;

/* loaded from: classes.dex */
public class z5 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175510a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f175511b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175512c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f175513d;

    public z5(y0 y0Var, String str, String str2, gj4.y2 y2Var) {
        this.f175513d = y0Var;
        this.f175510a = str;
        this.f175511b = str2;
        this.f175512c = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        StringBuilder sb6 = new StringBuilder();
        String str5 = this.f175510a;
        sb6.append(str5);
        sb6.append(" on cdn finish,  is success : %s, mediaid : %s, local id is : %s, mediaUrl : %s");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", sb6.toString(), Boolean.valueOf(z16), str2, str, str3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !str.equals(this.f175511b)) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this);
        y0 y0Var = this.f175513d;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            y0Var.f175435g = null;
        }
        gj4.y2 y2Var = this.f175512c;
        if (!z16) {
            y0Var.j5(y2Var, str5 + ":fail", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("serverId", str2);
        map.put("mediaUrl", str3);
        y0Var.j5(y2Var, str5 + ":ok", map);
    }
}
