package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.ProgressDialog;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKImageItem;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes.dex */
public class o0 implements com.tencent.mm.plugin.webview.model.n0 {

    /* renamed from: a */
    public final /* synthetic */ String f172380a;

    /* renamed from: b */
    public final /* synthetic */ q5 f172381b;

    /* renamed from: c */
    public final /* synthetic */ q0 f172382c;

    public o0(q0 q0Var, String str, q5 q5Var) {
        this.f172382c = q0Var;
        this.f172380a = str;
        this.f172381b = q5Var;
    }

    @Override // com.tencent.mm.plugin.webview.model.n0
    public void a(boolean z16, int i16, String str, String str2, String str3, String str4) throws Throwable {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiDownLoadImage", "doDownLoadImage, on cdn finish, is success : %b, local id : %s, media id is : %s", Boolean.valueOf(z16), str, str2);
        if (x8.K0(str2) || !str2.equals(this.f172380a)) {
            return;
        }
        com.tencent.mm.plugin.webview.modeltools.z.Ia().h(this);
        q0 q0Var = this.f172382c;
        ProgressDialog progressDialog = q0Var.f172409e;
        if (progressDialog != null) {
            progressDialog.dismiss();
            q0Var.f172409e = null;
        }
        q5 q5Var = this.f172381b;
        if (!z16) {
            q5Var.a("fail", null);
            return;
        }
        WebViewJSSDKFileItem webViewJSSDKFileItemB = com.tencent.mm.plugin.webview.modeltools.z.Ca().b(str);
        if ((webViewJSSDKFileItemB instanceof WebViewJSSDKImageItem) && x8.K0(webViewJSSDKFileItemB.f172705f)) {
            ((WebViewJSSDKImageItem) webViewJSSDKFileItemB).f();
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(gl.d4.COL_LOCALID, str);
        } catch (JSONException unused) {
        }
        q5Var.a(null, jSONObject);
    }
}
