package com.tencent.mm.app;

import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes11.dex */
public final /* synthetic */ class v3$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        ni.k kVar = ni.k.f311530q;
        ni.j jVar = new ni.j(kVar.f311534f, System.currentTimeMillis() - 0);
        Queue queue = kVar.f311532d;
        ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) queue;
        if (concurrentLinkedQueue.size() == 200) {
            concurrentLinkedQueue.poll();
        }
        concurrentLinkedQueue.offer(jVar);
        StringBuilder sb6 = new StringBuilder();
        Iterator it = ((ConcurrentLinkedQueue) queue).iterator();
        int i16 = 0;
        while (it.hasNext()) {
            i16++;
            sb6.append((ni.j) it.next());
            sb6.append("\n");
            if (i16 % 10 == 0) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "ANR History Message = " + ((Object) sb6), null);
                sb6 = new StringBuilder();
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMCrashReporter", "ANR History Message end = " + ((Object) sb6), null);
    }
}
