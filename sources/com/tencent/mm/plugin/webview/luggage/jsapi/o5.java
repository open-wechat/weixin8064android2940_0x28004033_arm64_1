package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.vfs.w6;

/* loaded from: classes12.dex */
public class o5 extends s5 {
    @Override // zc.c
    public String b() {
        return "uploadMediaFile";
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public int c() {
        return 0;
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void d(Context context, String str, q5 q5Var) {
    }

    @Override // com.tencent.mm.plugin.webview.luggage.jsapi.r5
    public void e(zc.b bVar) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadMediaFile", "invokeInOwn", null);
        String strOptString = bVar.f443392b.f380908c.optString("appId");
        String strOptString2 = bVar.f443392b.f380908c.optString(gl.d4.COL_LOCALID);
        boolean z16 = bVar.f443392b.f380908c.optInt("isShowProgressTips", 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiUploadMediaFile", "uploadMediaFile, appid = %s, localid = %s, isShowProgressTips = %b", strOptString, strOptString2, Boolean.valueOf(z16));
        if (x8.K0(strOptString) || x8.K0(strOptString2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiUploadMediaFile", "appId or localid is null or nil.", null);
            bVar.c("missing arguments", null);
            return;
        }
        l6 l6Var = new l6();
        zc.d dVar = bVar.f443391a;
        MMActivity mMActivity = (MMActivity) ((com.tencent.mm.plugin.webview.luggage.e0) dVar).f443406d;
        n5 n5Var = new n5(this, bVar, l6Var);
        l6Var.f172354a = mMActivity;
        l6Var.f172355b = (com.tencent.mm.plugin.webview.luggage.e0) dVar;
        l6Var.f172356c = strOptString;
        l6Var.f172357d = strOptString2;
        l6Var.f172358e = z16;
        l6Var.f172359f = n5Var;
        WebViewJSSDKFileItem webViewJSSDKFileItemA = com.tencent.mm.plugin.webview.luggage.util.g.a(strOptString2);
        if (webViewJSSDKFileItemA == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadMediaFileHelp", "item is null", null);
            ((n5) l6Var.f172359f).a(false, null);
            return;
        }
        if (webViewJSSDKFileItemA.f172710n == 1) {
            l6Var.c();
            return;
        }
        if (x8.K0(webViewJSSDKFileItemA.f172706g) || !w6.k(webViewJSSDKFileItemA.f172706g)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadMediaFileHelp", "origFilePath is not exist", null);
            ((n5) l6Var.f172359f).a(false, null);
        } else {
            if (com.tencent.mm.network.v2.a(l6Var.f172354a)) {
                l6Var.d();
                return;
            }
            String strG0 = x8.g0((int) w6.l(webViewJSSDKFileItemA.f172706g));
            MMActivity mMActivity2 = l6Var.f172354a;
            tw4.e1.G(mMActivity2, mMActivity2.getString(R.string.l6k, strG0), l6Var.f172354a.getString(R.string.yv), false, new u5(l6Var), new v5(l6Var));
        }
    }
}
