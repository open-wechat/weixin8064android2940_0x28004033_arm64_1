package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Intent;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKVideoItem;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.v9;
import java.util.HashMap;

/* loaded from: classes.dex */
public class f0 implements v9 {

    /* renamed from: d */
    public final /* synthetic */ g0 f172273d;

    public f0(g0 g0Var) {
        this.f172273d = g0Var;
    }

    @Override // com.tencent.mm.ui.qc
    public void mmOnActivityResult(int i16, int i17, Intent intent) {
        g0 g0Var = this.f172273d;
        if (i16 == (g0Var.hashCode() & 65535)) {
            if (i17 != -1) {
                if (i17 != 0) {
                    g0Var.h("fail", null);
                    return;
                } else {
                    g0Var.h("cancel", null);
                    return;
                }
            }
            if (intent == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mmOnActivityResult REQUEST_CHOOSE_MEDIA bundle is null,", null);
                g0Var.h("fail", null);
                return;
            }
            int intExtra = intent.getIntExtra("key_pick_local_media_callback_type", 0);
            if (intExtra != 1) {
                if (intExtra != 2) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "type:%d is error", Integer.valueOf(intExtra));
                    g0Var.h("fail", null);
                    return;
                }
                String stringExtra = intent.getStringExtra("key_pick_local_media_local_ids");
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "chooseMedia localIds:%s", stringExtra);
                if (x8.K0(stringExtra)) {
                    com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mmOnActivityResult REQUEST_CHOOSE_MEDIA image localIds is null", null);
                    g0Var.h("fail", null);
                    return;
                } else {
                    HashMap map = new HashMap();
                    map.put("type", 2);
                    map.put("localIds", stringExtra);
                    g0Var.h("", map);
                    return;
                }
            }
            String stringExtra2 = intent.getStringExtra("key_pick_local_media_local_id");
            String stringExtra3 = intent.getStringExtra("key_pick_local_media_thumb_local_id");
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "video localId:%s", stringExtra2);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "video thumbLocalId:%s", stringExtra3);
            if (x8.K0(stringExtra2)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mmOnActivityResult REQUEST_CHOOSE_MEDIA video localId is null", null);
                g0Var.h("fail", null);
                return;
            }
            WebViewJSSDKFileItem webViewJSSDKFileItemA = com.tencent.mm.plugin.webview.luggage.util.g.a(stringExtra2);
            if (webViewJSSDKFileItemA == null || !(webViewJSSDKFileItemA instanceof WebViewJSSDKVideoItem)) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.JsApiChooseMedia", "mmOnActivityResult REQUEST_CHOOSE_MEDIA nor the videoitem", null);
                g0Var.h("fail", null);
                return;
            }
            WebViewJSSDKVideoItem webViewJSSDKVideoItem = (WebViewJSSDKVideoItem) webViewJSSDKFileItemA;
            String strI = com.tencent.mm.plugin.webview.model.j5.i(stringExtra2, stringExtra3, webViewJSSDKVideoItem.f172722w, webViewJSSDKVideoItem.f172713q, webViewJSSDKVideoItem.f172712p, webViewJSSDKVideoItem.f172711o);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiChooseMedia", "after parse to json data : %s", strI);
            HashMap map2 = new HashMap();
            map2.put("type", 1);
            map2.put("localIds", strI);
            g0Var.h("", map2);
        }
    }
}
