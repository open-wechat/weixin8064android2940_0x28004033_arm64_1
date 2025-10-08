package com.tencent.mm.plugin.webview.modeltools;

import android.net.Uri;
import android.webkit.CookieManager;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes6.dex */
public abstract class c0 {

    /* renamed from: a */
    public static ArrayList f173192a;

    public static void a(List list) {
        CookieManager cookieManager = CookieManager.getInstance();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            m2.j("MicroMsg.WebView.SysWebViewDataCleanHelper", "cookies cleanup: url(%s)", str);
            String cookie = cookieManager.getCookie(str);
            LinkedList<String> linkedList = null;
            if (!x8.K0(cookie)) {
                String[] strArrSplit = cookie.split(";");
                int length = strArrSplit.length;
                for (int i16 = 0; i16 < length; i16++) {
                    strArrSplit[i16] = strArrSplit[i16].trim();
                }
                LinkedList linkedList2 = new LinkedList();
                for (String str2 : strArrSplit) {
                    if (!x8.K0(str2) && str2.contains("=")) {
                        linkedList2.add(str2.split("=")[0]);
                    }
                }
                if (!linkedList2.isEmpty()) {
                    linkedList = linkedList2;
                }
            }
            if (!x8.L0(linkedList)) {
                String[] strArrSplit2 = Uri.parse(str).getHost().split("\\.");
                String str3 = strArrSplit2.length <= 1 ? "" : strArrSplit2[strArrSplit2.length - 2] + "." + strArrSplit2[strArrSplit2.length - 1];
                for (String str4 : linkedList) {
                    if (!x8.K0(str4)) {
                        cookieManager.setCookie(str, str4 + "=");
                        cookieManager.setCookie(str, str4 + "=;path=/");
                        if (!x8.K0(str3)) {
                            cookieManager.setCookie(str3, str4 + "=;domain=." + str3 + ";path=/");
                        }
                    }
                }
            }
        }
    }
}
