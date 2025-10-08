package com.tencent.mm.plugin.performance.watchdogs;

import android.os.SystemClock;
import java.util.Collection;
import java.util.Iterator;

/* loaded from: classes11.dex */
public class d1 implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ThreadWatchDog f144233d;

    public d1(ThreadWatchDog threadWatchDog) {
        this.f144233d = threadWatchDog;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "MicroMsg.ThreadWatchDog";
    }

    @Override // java.lang.Runnable
    public void run() {
        ThreadWatchDog threadWatchDog = this.f144233d;
        long jUptimeMillis = SystemClock.uptimeMillis();
        try {
            threadWatchDog.mLastProcessThreadCount = threadWatchDog.mProcessThreadCount;
            threadWatchDog.mLastJavaThreadCount = threadWatchDog.mJavaThreadCount;
            threadWatchDog.mProcessThreadCount = a1.b();
            Collection collectionA = a1.a();
            Iterator it = collectionA.iterator();
            int iA = 0;
            while (it.hasNext()) {
                iA += ((y0) it.next()).a();
            }
            threadWatchDog.mJavaThreadCount = iA;
            String strReport = threadWatchDog.report();
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            long jUptimeMillis2 = SystemClock.uptimeMillis() - jUptimeMillis;
            int i16 = threadWatchDog.mJavaThreadCount;
            int i17 = threadWatchDog.mProcessThreadCount;
            if (strReport == null) {
                strReport = collectionA.toString();
            }
            ThreadWatchDog.dumpThreadCountInfo("ui", jUptimeMillis2, i16, i17, strReport);
        } finally {
            try {
            } finally {
            }
        }
    }
}
