package com.tencent.mm.plugin.webview.modeltools;

import com.tencent.mm.R;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import wq4.th0;
import wq4.uh0;

/* loaded from: classes6.dex */
public abstract class f1 {
    public static boolean a(URL url) throws IOException {
        List list = null;
        if (url == null) {
            m2.e("MicroMsg.WebViewReportOnLeaveHelper", "url is null", null);
            return false;
        }
        String host = url.getHost();
        if (x8.K0(host)) {
            m2.e("MicroMsg.WebViewReportOnLeaveHelper", "url host is empty", null);
            return false;
        }
        if (!rg0.j1.a()) {
            m2.e("MicroMsg.WebViewReportOnLeaveHelper", "account hasn't initialized", null);
            return false;
        }
        ho.e eVarA = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a();
        eVarA.getClass();
        String strA = ho.h.a(new String[]{"reportOnLeaveDomains", "domain"});
        ho.h hVarD = eVarA.d(1);
        if (hVarD != null && (hVarD instanceof ho.i)) {
            HashMap map = ((ho.i) hVarD).f263483f;
            if (map.containsKey("MPConfig")) {
                Object obj = ((HashMap) map.get("MPConfig")).get(strA);
                if (obj instanceof List) {
                    list = (List) obj;
                } else {
                    m2.s("MicroMsg.ConfigListInfoExtension", "get item list, but item object no instance of list", null);
                }
            }
        }
        if (list != null && !list.isEmpty()) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (host.equals((String) it.next())) {
                    return true;
                }
            }
        }
        Object[] objArr = new Object[2];
        objArr[0] = host;
        objArr[1] = Integer.valueOf(list != null ? list.size() : 0);
        m2.j("MicroMsg.WebViewReportOnLeaveHelper", "miss match for host string, current host: %s, config list size: %d", objArr);
        return host.equals(w9.a(R.string.fy9));
    }

    public static int b(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.WebViewReportOnLeaveHelper", "doReport invalid reportData %s", str);
            return -1;
        }
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new th0();
        lVar.f66575b = new uh0();
        lVar.f66576c = "/cgi-bin/mmbiz-bin/exitreport";
        lVar.f66577d = 1642;
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        ((th0) oVarA.f66620a.f66594a).f410756d = str;
        ((z30.i) ((com.tencent.mm.ipcinvoker.wx_extension.x) bv4.n0.c(com.tencent.mm.ipcinvoker.wx_extension.x.class))).aa(oVarA, new d1());
        return 0;
    }

    public static void c(String str) {
        if (x8.K0(str)) {
            m2.j("MicroMsg.WebViewReportOnLeaveHelper", "doReportMusic invalid reportData %s", str);
        } else {
            com.tencent.mm.ipcinvoker.extension.l.a(z9.f182649a, new IPCString(str), e1.class, null);
        }
    }
}
