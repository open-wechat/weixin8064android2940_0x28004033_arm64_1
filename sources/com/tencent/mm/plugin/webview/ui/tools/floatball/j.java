package com.tencent.mm.plugin.webview.ui.tools.floatball;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.page.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes6.dex */
public final class j extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        k kVar = k.f174155a;
        m2.j("MicroMsg.SearchFloatBallMgr", k2.NAME, null);
        int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.c0.clicfg_android_search_minimize_keepalive_duration, 0) * 1000;
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : k.f174156b.entrySet()) {
            String str = (String) entry.getKey();
            oh5.o oVar = (oh5.o) ((SoftReference) entry.getValue()).get();
            if (oVar != null && System.currentTimeMillis() - ((Number) oVar.f319917f).longValue() >= iSa) {
                arrayList.add(str);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            k.f174155a.c((String) it.next());
        }
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
    }
}
