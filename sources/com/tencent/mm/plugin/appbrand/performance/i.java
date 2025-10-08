package com.tencent.mm.plugin.appbrand.performance;

import android.os.HandlerThread;

/* loaded from: classes8.dex */
public enum i {
    INST;


    /* renamed from: d, reason: collision with root package name */
    public volatile HandlerThread f82257d;

    public HandlerThread h() {
        if (this.f82257d == null) {
            synchronized (this) {
                if (this.f82257d == null) {
                    int i16 = wd5.i.f391268b;
                    this.f82257d = wd5.f.a("MicroMsg.AppBrandPerformanceManager.DumpTraceThread", 5);
                    this.f82257d.start();
                }
            }
        }
        return this.f82257d;
    }
}
