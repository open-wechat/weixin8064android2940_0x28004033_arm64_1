package ca4;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes11.dex */
public final /* synthetic */ class q$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) q.f21431d;
        for (Map.Entry entry : concurrentHashMap.entrySet()) {
            if (jCurrentTimeMillis - ((s) entry.getValue()).f21435b > q.f21430c) {
                concurrentHashMap.remove(entry.getKey());
            }
        }
    }
}
