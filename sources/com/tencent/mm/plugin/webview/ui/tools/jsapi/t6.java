package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import java.util.HashMap;

/* loaded from: classes.dex */
public class t6 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175307a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175308b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f175309c;

    public t6(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f175309c = y0Var;
        this.f175307a = str;
        this.f175308b = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doUploadVoice, on cdn finish,  is success : %s, mediaid : %s, local id is : %s", Boolean.valueOf(z16), str2, str);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str) || !str.equals(this.f175307a)) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this);
        y0 y0Var = this.f175309c;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            y0Var.f175435g = null;
        }
        gj4.y2 y2Var = this.f175308b;
        if (!z16) {
            y0Var.j5(y2Var, "uploadVoice:fail", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("serverId", str2);
        y0Var.j5(y2Var, "uploadVoice:ok", map);
    }
}
