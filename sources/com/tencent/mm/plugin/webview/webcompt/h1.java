package com.tencent.mm.plugin.webview.webcompt;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.LinkedList;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import wq4.zr3;

/* loaded from: classes6.dex */
public final class h1 {

    /* renamed from: a, reason: collision with root package name */
    public static final h1 f177631a = new h1();

    /* renamed from: b, reason: collision with root package name */
    public static final Map f177632b = new ConcurrentHashMap();

    public static final void a(String url, LinkedList linkedList) {
        kotlin.jvm.internal.o.g(url, "url");
        if (linkedList != null) {
            String strC = f177631a.c(url);
            m2.j("MicroMsg.WebComptCache", "addJSAPIWebCompt " + linkedList.size(), null);
            if (strC != null) {
                ((ConcurrentHashMap) f177632b).put(strC, linkedList);
            }
        }
    }

    public final LinkedList b(String url, JSONArray list) {
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(list, "list");
        String strC = c(url);
        LinkedList linkedList = new LinkedList();
        LinkedList<zr3> linkedList2 = (LinkedList) ((ConcurrentHashMap) f177632b).get(strC);
        if (linkedList2 != null) {
            for (zr3 zr3Var : linkedList2) {
                int length = list.length();
                int i16 = 0;
                while (true) {
                    if (i16 >= length) {
                        break;
                    }
                    if (x8.D0((String) list.get(i16), zr3Var.f416346d)) {
                        linkedList.add(zr3Var);
                        break;
                    }
                    i16++;
                }
            }
        }
        return linkedList;
    }

    public final String c(String url) {
        if (!((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).o(url)) {
            return url;
        }
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        kotlin.jvm.internal.o.g(url, "url");
        return com.tencent.mm.plugin.brandservice.ui.timeline.preload.d.n(url);
    }
}
