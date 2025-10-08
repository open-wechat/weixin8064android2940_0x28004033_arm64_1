package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class q8 extends o8 {
    public q8(i8 i8Var) {
        super(null);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o8
    public String a() {
        return bs.w.TencentMap.h();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o8
    public void b(Context context, n8 n8Var, n8 n8Var2, String str) {
        if (context == null) {
            super.b(context, n8Var, n8Var2, str);
            return;
        }
        String str2 = String.format("sosomap://type=nav&tocoord=%f,%f", Double.valueOf(n8Var2.f175188b), Double.valueOf(n8Var2.f175187a));
        if (n8Var != null) {
            str2 = str2 + String.format("fromcoord=%f,%f", Double.valueOf(n8Var.f175188b), Double.valueOf(n8Var.f175187a));
            if (!com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                str2 = str2 + String.format("&from=%s", URLEncoder.encode(null));
            }
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = !com.tencent.mm.sdk.platformtools.x8.K0(null) ? null : "\u5730\u56fe\u9009\u70b9";
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse((str2 + String.format("&to=%s", URLEncoder.encode(str))) + "&referer=wx_client"));
        intent.setPackage(a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$TencentNavigateJumper", "goNavigate", "(Landroid/content/Context;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$TencentNavigateJumper", "goNavigate", "(Landroid/content/Context;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
