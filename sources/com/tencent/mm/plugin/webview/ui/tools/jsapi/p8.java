package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.map.lib.models.AccessibleTouchItem;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class p8 extends o8 {
    public p8(i8 i8Var) {
        super(null);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o8
    public String a() {
        return bs.w.SogouMap.h();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o8
    public void b(Context context, n8 n8Var, n8 n8Var2, String str) {
        String str2;
        if (context == null) {
            super.b(context, n8Var, n8Var2, str);
            return;
        }
        String str3 = String.format("wechatnav://type=nav&tocoord=%f,%f", Double.valueOf(n8Var2.f175187a), Double.valueOf(n8Var2.f175188b));
        if (n8Var != null) {
            str2 = str3 + String.format("&fromcoord=%f,%f", Double.valueOf(n8Var.f175187a), Double.valueOf(n8Var.f175188b));
            if (!com.tencent.mm.sdk.platformtools.x8.K0(null)) {
                str2 = str2 + String.format("&from=%s", URLEncoder.encode(null));
            }
        } else {
            str2 = str3 + String.format("&from=%s", AccessibleTouchItem.MY_LOCATION_PREFIX);
        }
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = !com.tencent.mm.sdk.platformtools.x8.K0(null) ? null : "\u76ee\u7684\u5730";
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2 + String.format("&to=%s", str)));
        intent.setPackage(a());
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$SogouNavigateJumper", "goNavigate", "(Landroid/content/Context;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$SogouNavigateJumper", "goNavigate", "(Landroid/content/Context;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
