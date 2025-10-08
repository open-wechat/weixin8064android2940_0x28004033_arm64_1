package com.tencent.mm.plugin.webview.model;

import java.util.ArrayList;
import java.util.Iterator;
import org.json.JSONArray;

/* loaded from: classes.dex */
public final class d {
    public d(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String url) {
        kotlin.jvm.internal.o.g(url, "url");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            ((sb0.a2) ((tb0.v0) bv4.n0.c(tb0.v0.class))).getClass();
            JSONArray jSONArrayOptJSONArray = mh4.i2.d("AISummary").optJSONArray("mpPrefixes");
            if (jSONArrayOptJSONArray != null) {
                int length = jSONArrayOptJSONArray.length();
                ArrayList arrayList = new ArrayList(length);
                for (int i16 = 0; i16 < length; i16++) {
                    arrayList.add(jSONArrayOptJSONArray.optString(i16));
                }
                if (!arrayList.isEmpty()) {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        kotlin.jvm.internal.o.d(str);
                        if (wk5.i0.w(url, str, false)) {
                            return true;
                        }
                    }
                }
                return false;
            }
        }
        if (((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).n(url)) {
            return true;
        }
        ((rj1.f0) ((sj1.u) rg0.j1.s(sj1.u.class))).getClass();
        return vk4.i.k(url);
    }
}
