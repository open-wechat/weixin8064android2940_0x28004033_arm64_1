package com.tencent.mm.plugin.webview.ui.tools;

import android.content.Intent;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes6.dex */
public final class p3 {
    public p3(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String url, Intent intent) {
        List arrayList;
        Object next;
        kotlin.jvm.internal.o.g(url, "url");
        kotlin.jvm.internal.o.g(intent, "intent");
        boolean zContains = false;
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_biz_webview_fullscreen_mode_android, 0) == 1) {
            if (com.tencent.mm.sdk.platformtools.a3.q()) {
                ho.e eVarA = ((com.tencent.mm.plugin.zero.a) ((eo4.e) rg0.j1.s(eo4.e.class))).a();
                List list = eVarA.f263469c;
                if (list.isEmpty()) {
                    list.addAll(eVarA.a());
                }
                arrayList = Collections.unmodifiableList(list);
            } else {
                arrayList = new ArrayList();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewActionBarHelper", "fullScreenMpLinkInfos size: " + arrayList.size(), null);
            Iterator it = arrayList.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (wk5.i0.x(wk5.n0.q0(url).toString(), ((io.a) next).f271255a, false, 2, null)) {
                    break;
                }
            }
            io.a aVar = (io.a) next;
            int intExtra = intent.getIntExtra(com.tencent.mm.ui.x2.f199141j, -1);
            if (aVar != null) {
                List list2 = aVar.f271256b;
                zContains = list2.isEmpty() ? true : list2.contains(Integer.valueOf(intExtra));
                Boolean boolValueOf = Boolean.valueOf(zContains);
                if (!boolValueOf.booleanValue()) {
                    boolValueOf = null;
                }
                if (boolValueOf != null) {
                    boolValueOf.booleanValue();
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebViewActionBarHelper", "check should fullscreen Match url: " + url + ", urlPrefix: " + aVar.f271255a + " itemShowType: " + intExtra, null);
                }
            }
        }
        return zContains;
    }
}
