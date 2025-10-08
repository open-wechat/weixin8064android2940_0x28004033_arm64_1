package com.tencent.mm.plugin.appbrand.debugger;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes8.dex */
public final class f0 {
    public f0(kotlin.jvm.internal.i iVar) {
    }

    public final void a() {
        if (!vs4.c.a()) {
            g0.f73324f.clear();
            return;
        }
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.c0.clicfg_weapp_all_debug_mode_appidlist, "", true);
        kotlin.jvm.internal.o.f(strFa, "getExpt(...)");
        g0.f73323e = strFa;
        CopyOnWriteArrayList copyOnWriteArrayList = g0.f73324f;
        copyOnWriteArrayList.clear();
        String str = g0.f73323e;
        if (str == null) {
            kotlin.jvm.internal.o.o("exptVal");
            throw null;
        }
        List listB0 = wk5.n0.b0(str, new String[]{"#"}, false, 0, 6, null);
        ArrayList arrayList = new ArrayList();
        for (Object obj : listB0) {
            if (((String) obj).length() > 0) {
                arrayList.add(obj);
            }
        }
        copyOnWriteArrayList.addAll(arrayList);
    }
}
