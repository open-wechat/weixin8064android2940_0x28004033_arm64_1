package com.tencent.mm.booter;

/* loaded from: classes11.dex */
public class f implements Runnable {
    public f(CoreService coreService) {
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "KeepAliveService.scheduleKeepAliveJob() flag:%s", Boolean.valueOf(KeepAliveService.a()));
    }
}
