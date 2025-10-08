package com.tencent.mm.app.plugin;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.app.plugin.URISpanHandlerSet;
import com.tencent.mm.protocal.GeneralControlWrapper;
import com.tencent.mm.protocal.JsapiPermissionWrapper;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import qo4.m2;
import qo4.y1;

/* loaded from: classes7.dex */
public class j implements y1 {
    public static void a(Context context, String str, boolean z16) {
        Intent intent = new Intent();
        intent.putExtra("rawUrl", str);
        intent.putExtra("showShare", z16);
        intent.putExtra("show_bottom", false);
        intent.putExtra("needRedirect", false);
        intent.putExtra("hardcode_jspermission", JsapiPermissionWrapper.f181713h);
        intent.putExtra("hardcode_general_ctrl", GeneralControlWrapper.f181710e);
        oq4.l.j(context, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
    }

    public final boolean b(Context context, String str, boolean z16, m2 m2Var, Bundle bundle) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMURIJumpHandler", "jumpToUIInternal, context is null!", null);
            return false;
        }
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMURIJumpHandler", "jumpToUIInternal url is null", null);
            return false;
        }
        if (str.startsWith("weixin://openSpecificView/")) {
            return d(context, str, new Object[0]);
        }
        s sVarL = s.l();
        ArrayList arrayList = sVarL.f51089h;
        arrayList.size();
        ArrayList arrayList2 = sVarL.f51090i;
        arrayList2.size();
        ArrayList arrayList3 = sVarL.f51091m;
        arrayList3.size();
        sVarL.f51088g = context;
        URISpanHandlerSet uRISpanHandlerSet = sVarL.f51087f;
        uRISpanHandlerSet.f50999a = context;
        if (x8.K0(str)) {
            sVarL.f51088g = null;
            uRISpanHandlerSet.f50999a = null;
            return false;
        }
        Iterator it = arrayList.iterator();
        while (true) {
            if (!it.hasNext()) {
                Iterator it5 = arrayList2.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        Iterator it6 = arrayList3.iterator();
                        while (it6.hasNext()) {
                            if (((URISpanHandlerSet.BaseUriSpanHandler) it6.next()).f(str, z16, m2Var, bundle)) {
                                sVarL.f51088g = null;
                                uRISpanHandlerSet.f50999a = null;
                            }
                        }
                        sVarL.f51088g = null;
                        uRISpanHandlerSet.f50999a = null;
                        return false;
                    }
                    if (((URISpanHandlerSet.BaseUriSpanHandler) it5.next()).f(str, z16, m2Var, bundle)) {
                        sVarL.f51088g = null;
                        uRISpanHandlerSet.f50999a = null;
                        break;
                    }
                }
            } else if (((URISpanHandlerSet.BaseUriSpanHandler) it.next()).f(str, z16, m2Var, bundle)) {
                sVarL.f51088g = null;
                uRISpanHandlerSet.f50999a = null;
                break;
            }
        }
        return true;
    }

    public boolean c(Context context, String str, boolean z16, m2 m2Var) {
        if (context == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMURIJumpHandler", "jumpToURLWithCallback, context is null!", null);
            return false;
        }
        if (!str.startsWith("http")) {
            if (!b(context, str, z16, m2Var, null)) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.MMURIJumpHandler", "jumpToUI failed, uri:%s", str);
            }
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str));
        intent.addFlags(268435456);
        try {
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/app/plugin/MMURIJumpHandler", "openLinkInBrowser", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/app/plugin/MMURIJumpHandler", "openLinkInBrowser", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            return true;
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMURIJumpHandler", "openLinkInBrowser fail:%s", e16.getMessage());
            return true;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:329:0x026c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean d(android.content.Context r17, java.lang.String r18, java.lang.Object... r19) {
        /*
            Method dump skipped, instructions count: 2120
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.app.plugin.j.d(android.content.Context, java.lang.String, java.lang.Object[]):boolean");
    }
}
