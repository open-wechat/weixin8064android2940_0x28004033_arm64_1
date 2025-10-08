package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import java.util.HashMap;

/* loaded from: classes.dex */
public class v6 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175372a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175373b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f175374c;

    public v6(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f175374c = y0Var;
        this.f175372a = str;
        this.f175373b = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doDownloadVoice, on cdn finish, is success : %b, local id : %s, media id is : %s", Boolean.valueOf(z16), str, str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || !str2.equals(this.f175372a)) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this);
        y0 y0Var = this.f175374c;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            y0Var.f175435g = null;
        }
        gj4.y2 y2Var = this.f175373b;
        if (!z16) {
            y0Var.j5(y2Var, "downloadVoice:fail", null);
            return;
        }
        HashMap map = new HashMap();
        map.put(gl.d4.COL_LOCALID, str);
        y0Var.j5(y2Var, "downloadVoice:ok", map);
    }
}
