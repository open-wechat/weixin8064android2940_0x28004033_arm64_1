package com.tencent.mm.plugin.brandservice.ui.timeline.preload;

import android.net.Uri;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import wq4.n8;
import wq4.si5;
import wq4.ti5;

/* loaded from: classes6.dex */
public abstract class d {

    /* renamed from: a */
    public static final ConcurrentHashMap f88843a = new ConcurrentHashMap();

    /* renamed from: b */
    public static final ConcurrentHashMap f88844b = new ConcurrentHashMap();

    /* renamed from: c */
    public static final ConcurrentHashMap f88845c = new ConcurrentHashMap();

    public static final void a(String domain) {
        kotlin.jvm.internal.o.g(domain, "domain");
        String strG = g(domain, false, 2, null);
        LinkedList linkedList = new LinkedList();
        synchronized (a.class) {
            ConcurrentLinkedDeque<String> concurrentLinkedDeque = (ConcurrentLinkedDeque) f88845c.get(strG);
            if (concurrentLinkedDeque != null) {
                for (String str : concurrentLinkedDeque) {
                    String str2 = (String) f88843a.remove(str);
                    if (str2 != null) {
                        linkedList.add(str2);
                    }
                    String str3 = (String) f88844b.remove(str);
                    if (str3 != null) {
                        linkedList.add(str3);
                    }
                }
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("AppMsgContextEx", "clearDomain:" + domain + '#' + strG + ", [" + ph5.n0.e0(linkedList, ",", null, null, 0, null, null, 62, null) + ']', null);
    }

    public static final r6 b(r6 r6Var) throws IOException {
        kotlin.jvm.internal.o.g(r6Var, "<this>");
        if (!r6Var.m()) {
            String strQ = r6Var.q();
            kotlin.jvm.internal.o.d(strQ);
            z7 z7VarA = z7.a(strQ);
            String str = z7VarA.f199965f;
            if (str != null) {
                String strK = e8.k(str, false, false);
                if (!str.equals(strK)) {
                    z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
                }
            }
            com.tencent.mm.vfs.z2 z2VarO = com.tencent.mm.vfs.a3.f199467a.o(z7VarA, null);
            if (z2VarO.a()) {
                z2VarO.f199952a.t(z2VarO.f199953b);
            }
            r6Var.k();
        }
        return r6Var;
    }

    public static final r6 c(com.tencent.mm.sdk.platformtools.j3 j3Var, String contentId) {
        kotlin.jvm.internal.o.g(j3Var, "<this>");
        kotlin.jvm.internal.o.g(contentId, "contentId");
        r6 r6Var = (r6) j3Var.d(contentId);
        if (r6Var != null) {
            return f(r6Var, contentId);
        }
        return null;
    }

    public static final String d(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return "_content_" + q(url, false, 2, null);
    }

    public static final String e(n8 n8Var) {
        kotlin.jvm.internal.o.g(n8Var, "<this>");
        String Url = n8Var.f405470d;
        kotlin.jvm.internal.o.f(Url, "Url");
        return d(Url);
    }

    public static final r6 f(r6 r6Var, String str) {
        return new r6(r6Var.t() + '/' + str);
    }

    public static String g(String domain, boolean z16, int i16, Object obj) {
        if ((i16 & 2) != 0) {
            z16 = false;
        }
        kotlin.jvm.internal.o.g(domain, "domain");
        StringBuilder sb6 = new StringBuilder("_domain_");
        sb6.append(z16 ? "fetch_" : "");
        sb6.append(domain.hashCode());
        return sb6.toString();
    }

    public static final String h(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return "_info_" + p(url, false);
    }

    public static final String i(String url, boolean z16) {
        kotlin.jvm.internal.o.g(url, "url");
        return "_web_" + p(url, z16);
    }

    public static final String j(String str) {
        kotlin.jvm.internal.o.g(str, "<this>");
        try {
            String host = Uri.parse(vk4.i.h(str)).getHost();
            return host == null ? "unknow" : host;
        } catch (Exception unused) {
            return "unknow";
        }
    }

    public static final String k(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return "_info_" + q(url, false, 2, null);
    }

    public static final String l(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return "_invalid_" + q(url, false, 2, null);
    }

    public static final int m(int i16) {
        byte[] bArrJ = v1.g().j("_msg_scene_strip");
        boolean z16 = false;
        if (bArrJ != null) {
            if (!(bArrJ.length == 0)) {
                z16 = true;
            }
        }
        if (!z16) {
            return 10;
        }
        ti5 ti5Var = new ti5();
        ti5Var.parseFrom(bArrJ);
        LinkedList<si5> SceneControlList = ti5Var.f410790d;
        kotlin.jvm.internal.o.f(SceneControlList, "SceneControlList");
        for (si5 si5Var : SceneControlList) {
            if (si5Var.f409889d == i16) {
                if (si5Var.f409890e > 0) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgContextEx", "strip " + i16 + ':' + si5Var.f409890e, null);
                    return si5Var.f409890e;
                }
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgContextEx", "strip error " + i16 + ':' + si5Var.f409890e, null);
            }
        }
        return 10;
    }

    public static final String n(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        return q(url, false, 2, null);
    }

    public static final String o(String host, String resUrl) {
        kotlin.jvm.internal.o.g(host, "host");
        kotlin.jvm.internal.o.g(resUrl, "resUrl");
        return host + "/_web_res_" + q(resUrl, false, 2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x00b5 A[Catch: Exception -> 0x00c1, TryCatch #1 {Exception -> 0x00c1, blocks: (B:90:0x008c, B:92:0x0092, B:94:0x0098, B:99:0x00a4, B:101:0x00ac, B:106:0x00bc, B:105:0x00b5), top: B:128:0x008c }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.String p(java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 351
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.p(java.lang.String, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x00c4 A[Catch: Exception -> 0x00d0, TryCatch #0 {Exception -> 0x00d0, blocks: (B:87:0x009a, B:89:0x00a0, B:91:0x00a6, B:96:0x00b3, B:98:0x00bb, B:103:0x00cb, B:102:0x00c4), top: B:122:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x00b0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.lang.String q(java.lang.String r8, boolean r9, int r10, java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 366
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.q(java.lang.String, boolean, int, java.lang.Object):java.lang.String");
    }

    public static final r4 r() {
        r4 r4VarI = r4.I("mpRelateData_" + (com.tencent.mm.sdk.platformtools.a3.q() ? rg0.j1.b().h() : rg0.m.i()), 2, null);
        kotlin.jvm.internal.o.f(r4VarI, "getMMKV(...)");
        return r4VarI;
    }

    public static final void s(String shortUrl, String longUrl) {
        kotlin.jvm.internal.o.g(shortUrl, "shortUrl");
        kotlin.jvm.internal.o.g(longUrl, "longUrl");
        String strC = vk4.i.c(shortUrl, false);
        String strN = n(longUrl);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgContextEx", "setShortUrlId id:" + strN, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgContextEx", "setShortUrlId shortUrl:" + strC, null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsgContextEx", "setShortUrlId longUrl:".concat(longUrl), null);
        r().A("short_url_" + strC, strN);
        f88843a.put(strC, strN);
    }
}
