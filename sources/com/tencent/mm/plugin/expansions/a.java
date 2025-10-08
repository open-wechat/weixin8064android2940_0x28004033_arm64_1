package com.tencent.mm.plugin.expansions;

import a10.s0;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        ((s0) ((b10.y) n0.c(b10.y.class))).ya();
        if (!((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.c0.clicfg_delivery_preload_so, false)) {
            m2.j("MicroMsg.exp.Delivery", "skip preload so", null);
            return;
        }
        for (String str : Delivery.baseSoDepsMap.keySet()) {
            m2.j("MicroMsg.exp.Delivery", "start preloadLibrary, libName: " + str, null);
            try {
                Delivery.loadLibraryImpl(str, false);
            } catch (Throwable th6) {
                m2.e("MicroMsg.exp.Delivery", "preloadLibrary fail, e = " + th6.getMessage(), null);
            }
        }
        m2.j("MicroMsg.exp.Delivery", "finish preloadLibrary", null);
    }
}
