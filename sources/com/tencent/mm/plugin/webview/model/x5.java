package com.tencent.mm.plugin.webview.model;

import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes.dex */
public abstract class x5 {

    /* renamed from: a, reason: collision with root package name */
    public static final Map f173136a = new HashMap();

    public static void a(String str, String str2) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewSharedUrlCache", "rawurl:[%s], shareUrl:[%s]", str, str2);
        if (x8.K0(str) || x8.K0(str2)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewSharedUrlCache", "rawurl is null or share url is null", null);
            return;
        }
        Map map = f173136a;
        if (((HashMap) map).containsKey(str)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewSharedUrlCache", "has add this rawurl", null);
        } else {
            ((HashMap) map).put(str, str2);
        }
    }

    public static String b(String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebviewSharedUrlCache", "rawUrl:[%s]", str);
        if (x8.K0(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.WebviewSharedUrlCache", "rawUrl is null", null);
            return null;
        }
        Map map = f173136a;
        String str2 = (String) ((HashMap) map).get(str);
        if (x8.K0(str2)) {
            int iIndexOf = str.indexOf("#");
            str2 = (String) ((HashMap) map).get(iIndexOf < 0 ? str : str.substring(0, iIndexOf));
        }
        if (x8.K0(str2)) {
            if (str.startsWith("https://" + w9.a(R.string.fy9) + "/")) {
                str2 = (String) ((HashMap) map).get(str.replaceFirst("https://", "http://"));
            }
        }
        return x8.K0(str2) ? str : str2;
    }
}
