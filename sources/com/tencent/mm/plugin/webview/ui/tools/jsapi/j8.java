package com.tencent.mm.plugin.webview.ui.tools.jsapi;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class j8 extends o8 {
    public j8(i8 i8Var) {
        super(null);
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o8
    public String a() {
        return bs.w.BaiduMap.h();
    }

    @Override // com.tencent.mm.plugin.webview.ui.tools.jsapi.o8
    public void b(Context context, n8 n8Var, n8 n8Var2, String str) {
        if (context == null) {
            super.b(context, n8Var, n8Var2, str);
            return;
        }
        String str2 = String.format("baidumap://map/direction?destination=%f,%f&mode=driving", Double.valueOf(n8Var2.f175187a), Double.valueOf(n8Var2.f175188b));
        if (n8Var != null) {
            str2 = str2 + String.format("origin=%f,%f", Double.valueOf(n8Var.f175187a), Double.valueOf(n8Var.f175188b));
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str2 + "&src=webapp.car.carroutelistmappg.weixindrivenav"));
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$BaiduNavigateJumper", "goNavigate", "(Landroid/content/Context;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$BaiduNavigateJumper", "goNavigate", "(Landroid/content/Context;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Lcom/tencent/mm/plugin/webview/ui/tools/jsapi/OpenMapNavigator$Location;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.OpenMapNavigator", e16, "", new Object[0]);
        }
    }
}
