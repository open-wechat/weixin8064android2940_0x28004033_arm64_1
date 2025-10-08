package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.content.Context;
import android.widget.LinearLayout;
import com.tencent.mm.plugin.webview.ui.tools.widget.input.WebViewInputFooter;
import java.util.HashMap;

/* loaded from: classes6.dex */
public class m5 extends s5 {
    @Override // zc.c
    public String b() {
        return d51.i.NAME;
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
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.JsApiShowSmileyPanel", "invokeInOwn", null);
        com.tencent.mm.plugin.webview.luggage.e0 e0Var = (com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a;
        int iIntValue = 0;
        if (e0Var.f172159v != null) {
            long id6 = Thread.currentThread().getId();
            com.tencent.mm.sdk.platformtools.q3 q3Var = e0Var.M;
            if (id6 == q3Var.getLooper().getThread().getId()) {
                WebViewInputFooter webViewInputFooter = e0Var.f172159v;
                webViewInputFooter.setVisibility(0);
                LinearLayout linearLayout = webViewInputFooter.f177129q;
                if (linearLayout != null) {
                    linearLayout.setVisibility(8);
                }
                webViewInputFooter.f177131s = true;
                webViewInputFooter.f177122g = 1;
                iIntValue = webViewInputFooter.c();
            } else {
                iIntValue = ((Integer) new com.tencent.mm.plugin.webview.luggage.q0(e0Var, 1000L, 0).a(q3Var)).intValue();
            }
        }
        if (iIntValue <= 0) {
            bVar.c("fail", null);
            return;
        }
        HashMap map = new HashMap();
        map.put("height", Integer.valueOf(is4.a.c(((com.tencent.mm.plugin.webview.luggage.e0) bVar.f443391a).f443406d, iIntValue)));
        bVar.d(map);
    }
}
