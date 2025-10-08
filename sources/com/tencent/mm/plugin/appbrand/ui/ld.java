package com.tencent.mm.plugin.appbrand.ui;

import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class ld implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public static final ld f84624d = new ld();

    @Override // java.lang.Runnable
    public final void run() {
        ConcurrentHashMap concurrentHashMap = v9.f85059a;
        Iterator it = v9.f85059a.entrySet().iterator();
        while (it.hasNext()) {
            ((di5.a) ((Map.Entry) it.next()).getValue()).invoke();
        }
    }
}
