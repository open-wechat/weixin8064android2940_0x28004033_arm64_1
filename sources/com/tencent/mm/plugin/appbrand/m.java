package com.tencent.mm.plugin.appbrand;

import android.content.res.Configuration;
import com.tencent.tinker.entry.ApplicationLike;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;

/* loaded from: classes8.dex */
public final class m implements sg0.q {
    @Override // sg0.q
    public void Df(ApplicationLike applicationLike, Configuration configuration) {
    }

    @Override // sg0.q
    public void H3(ApplicationLike applicationLike, int i16) {
        boolean zIsEmpty;
        LinkedHashMap linkedHashMap = l.f79339a;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandBridge", "onTrimMemory level=%d", Integer.valueOf(i16));
        boolean z16 = false;
        if (i16 == 5 || i16 == 10 || i16 == 15) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_recycle_runtime_on_low_memory_moderate, 1) == 1) {
                ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
                if (com.tencent.mm.plugin.performance.watchdogs.a.f144199f) {
                    z16 = true;
                }
            }
            if (z16) {
                synchronized (l.f79340b) {
                    Iterator it = new LinkedList(l.f79339a.values()).iterator();
                    while (it.hasNext()) {
                        k6 k6Var = (k6) it.next();
                        if (!k6Var.U) {
                            l.f79339a.remove(k6Var.f70470m);
                            k6Var.C2(new h());
                        }
                    }
                }
                return;
            }
            return;
        }
        if (i16 == 60 || i16 == 80) {
            LinkedHashMap linkedHashMap2 = l.f79340b;
            synchronized (linkedHashMap2) {
                zIsEmpty = linkedHashMap2.isEmpty();
            }
            if (zIsEmpty) {
                int i17 = com.tencent.mm.sdk.platformtools.z.f182623h;
                if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_android_appbrand_recycle_backgroud_spare_appbrand_process, (671092576 > i17 || i17 >= 671092736) ? 0 : 1) == 1) {
                    ((com.tencent.mm.feature.performance.c2) ((c70.h3) bv4.n0.c(c70.h3.class))).getClass();
                    if (com.tencent.mm.plugin.performance.watchdogs.a.f144199f) {
                        z16 = true;
                    }
                }
                if (z16) {
                    com.tencent.mm.plugin.appbrand.app.l0.c(com.tencent.mm.plugin.appbrand.app.p0.BACKGROUND_MODERATE_AND_SPARE);
                }
            }
        }
    }

    @Override // sg0.q
    public void H4(ApplicationLike applicationLike) {
    }

    @Override // sg0.q
    public void pc(ApplicationLike applicationLike) {
    }
}
