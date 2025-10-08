package com.tencent.mm.feature.performance;

import com.tencent.mm.plugin.performance.watchdogs.ThreadWatchDog;
import fl0.a5;

/* loaded from: classes11.dex */
public final /* synthetic */ class h2$$a implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        ((a5) ((com.tencent.mm.feature.performance.api.a) bv4.n0.c(com.tencent.mm.feature.performance.api.a.class))).getClass();
        ThreadWatchDog.dumpThreadCountBg();
    }
}
