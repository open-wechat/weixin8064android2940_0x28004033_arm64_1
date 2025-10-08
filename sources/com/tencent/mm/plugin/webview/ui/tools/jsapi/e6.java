package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import java.util.HashMap;

/* loaded from: classes.dex */
public class e6 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f174972a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f174973b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f174974c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y0 f174975d;

    public e6(y0 y0Var, String str, String str2, gj4.y2 y2Var) {
        this.f174975d = y0Var;
        this.f174972a = str;
        this.f174973b = str2;
        this.f174974c = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        StringBuilder sb6 = new StringBuilder();
        String str5 = this.f174972a;
        sb6.append(str5);
        sb6.append(", on cdn finish,  is success : %s, mediaId : %s, local id is : %s, mediaUrl : %s");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", sb6.toString(), Boolean.valueOf(z16), str2, str, str3);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        String str6 = this.f174973b;
        if (str.equals(str6)) {
            y0 y0Var = this.f174975d;
            ((HashMap) y0Var.X).remove(str6);
            com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this);
            ProgressDialog progressDialog = y0Var.f175435g;
            if (progressDialog != null) {
                progressDialog.dismiss();
                y0Var.f175435g = null;
            }
            y0.I3(y0Var);
            gj4.y2 y2Var = this.f174974c;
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
}
