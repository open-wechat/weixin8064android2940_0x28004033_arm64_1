package com.tencent.mm.console;

import android.content.Intent;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedQueue;

/* loaded from: classes4.dex */
public class p1 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        int intExtra = intent.getIntExtra("type", Integer.MAX_VALUE);
        int intExtra2 = intent.getIntExtra("error", 0);
        if (intExtra == Integer.MAX_VALUE || intExtra2 == 0) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.Shell", "kiro set Test.pushNextErrorRet(type=%d, err=%d)", Integer.valueOf(intExtra), Integer.valueOf(intExtra2));
        HashMap map = yy0.o1.Y;
        synchronized (map) {
            ConcurrentLinkedQueue concurrentLinkedQueue = (ConcurrentLinkedQueue) map.get(Integer.valueOf(intExtra));
            if (concurrentLinkedQueue == null) {
                concurrentLinkedQueue = new ConcurrentLinkedQueue();
                map.put(Integer.valueOf(intExtra), concurrentLinkedQueue);
            }
            concurrentLinkedQueue.add(Integer.valueOf(intExtra2));
        }
    }
}
