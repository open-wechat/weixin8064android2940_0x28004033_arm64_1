package com.tencent.mm.plugin.appbrand;

import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public class k implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        boolean zIsEmpty;
        LinkedHashMap linkedHashMap = l.f79340b;
        synchronized (linkedHashMap) {
            zIsEmpty = linkedHashMap.isEmpty();
        }
        if (zIsEmpty) {
            com.tencent.mm.plugin.appbrand.app.l0.c(com.tencent.mm.plugin.appbrand.app.p0.NO_RUNTIMES_LEFT);
        }
    }
}
