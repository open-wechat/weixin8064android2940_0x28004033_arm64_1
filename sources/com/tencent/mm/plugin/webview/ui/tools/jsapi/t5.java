package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.app.ProgressDialog;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import java.util.HashMap;

/* loaded from: classes.dex */
public class t5 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f175304a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175305b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ y0 f175306c;

    public t5(y0 y0Var, String str, gj4.y2 y2Var) {
        this.f175306c = y0Var;
        this.f175304a = str;
        this.f175305b = y2Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MsgHandler", "doDownLoadImage, on cdn finish, is success : %b, local id : %s, media id is : %s", Boolean.valueOf(z16), str, str2);
        if (com.tencent.mm.sdk.platformtools.x8.K0(str2) || !str2.equals(this.f175304a)) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this);
        y0 y0Var = this.f175306c;
        ProgressDialog progressDialog = y0Var.f175435g;
        if (progressDialog != null) {
            progressDialog.dismiss();
            y0Var.f175435g = null;
        }
        gj4.y2 y2Var = this.f175305b;
        if (!z16) {
            y0Var.j5(y2Var, "downloadImage:fail", null);
            return;
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
        if ((webViewJSSDKFileItemB instanceof WebViewJSSDKImageItem) && com.tencent.mm.sdk.platformtools.x8.K0(webViewJSSDKFileItemB.f172705f)) {
            ((WebViewJSSDKImageItem) webViewJSSDKFileItemB).f();
        }
        HashMap map = new HashMap();
        map.put(gl.d4.COL_LOCALID, str);
        y0Var.j5(y2Var, "downloadImage:ok", map);
    }
}
