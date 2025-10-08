package com.tencent.mm.plugin.webview.model;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.r6;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes6.dex */
public abstract class n3 {

    /* renamed from: a */
    public static final Set f172964a;

    static {
        HashSet hashSet = new HashSet();
        f172964a = hashSet;
        hashSet.add("file:///android_asset/");
        String strH = vj0.b.h();
        if (!x8.K0(strH)) {
            strH = vj0.b.h();
        }
        r6 r6Var = new r6(com.tencent.mm.plugin.websearch.o1.f(0).l());
        hashSet.add("file://" + r6Var.o());
        StringBuilder sb6 = new StringBuilder("file://");
        ((sb0.a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).getClass();
        sb6.append(com.tencent.mm.plugin.websearch.o1.f(3).l());
        hashSet.add(sb6.toString());
        r6 r6Var2 = new r6(vj0.b.D(), com.tencent.mm.plugin.websearch.o1.f(0).h());
        hashSet.add("file://" + r6Var2.o());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.URLFilter", "add webview UI FILE URL WHITE LIST data: %s sdcard:%s", r6Var.o(), r6Var2.o());
        r6 r6Var3 = new r6(strH, "emoji/res");
        hashSet.add("file://" + r6Var3.o());
        r6 r6Var4 = new r6(vj0.b.D(), "emoji/res");
        hashSet.add("file://" + r6Var4.o());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.URLFilter", "add webview UI FILE URL WHITE LIST data: %s sdcard:%s", r6Var3.o(), r6Var4.o());
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.URLFilter", "WebViewUI white list path : %s", (String) it.next());
        }
    }

    public static boolean a(String str) {
        if (yy0.o1.f440465o) {
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.URLFilter", "skipLoadUrlCheck", null);
            return true;
        }
        if (x8.K0(str)) {
            return true;
        }
        String lowerCase = str.toLowerCase();
        if (lowerCase.startsWith("about:blank")) {
            return false;
        }
        if (!lowerCase.startsWith("file://")) {
            if (x8.K0(Uri.parse(lowerCase).getHost())) {
                return true;
            }
            return !r4.getHost().contains(ue.t.a());
        }
        Iterator it = ((HashSet) f172964a).iterator();
        while (it.hasNext()) {
            if (lowerCase.startsWith((String) it.next())) {
                return true;
            }
        }
        return false;
    }
}
