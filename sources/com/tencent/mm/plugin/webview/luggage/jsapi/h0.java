package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class h0 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ zc.b f172292d;

    /* renamed from: e */
    public final /* synthetic */ MMActivity f172293e;

    public h0(zc.b bVar, MMActivity mMActivity) {
        this.f172292d = bVar;
        this.f172293e = mMActivity;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        v9 v9Var;
        v9 v9Var2;
        MMActivity mMActivity = this.f172293e;
        zc.b bVar = this.f172292d;
        if (i16 != 45) {
            if (i16 == 32) {
                if (i17 == -1) {
                    String stringExtra = intent.getStringExtra("key_pick_local_media_local_id");
                    if (x8.K0(stringExtra)) {
                        bVar.c("fail", null);
                    } else {
                        WebViewJSSDKFileItem webViewJSSDKFileItemA = com.tencent.mm.plugin.webview.luggage.util.g.a(stringExtra);
                        if (webViewJSSDKFileItemA == null || !(webViewJSSDKFileItemA instanceof WebViewJSSDKVideoItem)) {
                            v9Var = null;
                            bVar.c("fail", null);
                        } else {
                            WebViewJSSDKVideoItem webViewJSSDKVideoItem = (WebViewJSSDKVideoItem) webViewJSSDKFileItemA;
                            HashMap map = new HashMap();
                            map.put(gl.d4.COL_LOCALID, stringExtra);
                            map.put("duration", Integer.valueOf(webViewJSSDKVideoItem.f172722w));
                            map.put("height", Integer.valueOf(webViewJSSDKVideoItem.f172713q));
                            map.put("size", Integer.valueOf(webViewJSSDKVideoItem.f172711o));
                            map.put("width", Integer.valueOf(webViewJSSDKVideoItem.f172712p));
                            bVar.d(map);
                        }
                    }
                    v9Var = null;
                } else if (i17 != 0) {
                    v9Var = null;
                    bVar.c("fail", null);
                } else {
                    v9Var = null;
                    bVar.c("cancel", null);
                }
                mMActivity.mmSetOnActivityResultCallback(v9Var);
                return;
            }
            return;
        }
        if (i17 == -1) {
            String stringExtra2 = intent.getStringExtra("key_pick_local_media_local_id");
            String stringExtra3 = intent.getStringExtra("key_pick_local_media_thumb_local_id");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "localId:%s", stringExtra2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseVideo", "thumbLocalId:%s", stringExtra3);
            if (x8.K0(stringExtra2)) {
                bVar.c("fail", null);
            } else {
                WebViewJSSDKFileItem webViewJSSDKFileItemA2 = com.tencent.mm.plugin.webview.luggage.util.g.a(stringExtra2);
                if (webViewJSSDKFileItemA2 == null || !(webViewJSSDKFileItemA2 instanceof WebViewJSSDKVideoItem)) {
                    v9Var2 = null;
                    bVar.c("fail", null);
                } else {
                    WebViewJSSDKVideoItem webViewJSSDKVideoItem2 = (WebViewJSSDKVideoItem) webViewJSSDKFileItemA2;
                    HashMap map2 = new HashMap();
                    map2.put(gl.d4.COL_LOCALID, stringExtra2);
                    map2.put("duration", Integer.valueOf(webViewJSSDKVideoItem2.f172722w));
                    map2.put("height", Integer.valueOf(webViewJSSDKVideoItem2.f172713q));
                    map2.put("size", Integer.valueOf(webViewJSSDKVideoItem2.f172711o));
                    map2.put("width", Integer.valueOf(webViewJSSDKVideoItem2.f172712p));
                    map2.put("thumbLocalId", stringExtra3);
                    bVar.d(map2);
                }
            }
            v9Var2 = null;
        } else if (i17 != 0) {
            bVar.c("fail", null);
            v9Var2 = null;
        } else {
            bVar.c("cancel", null);
            v9Var2 = null;
        }
        mMActivity.mmSetOnActivityResultCallback(v9Var2);
    }
}
