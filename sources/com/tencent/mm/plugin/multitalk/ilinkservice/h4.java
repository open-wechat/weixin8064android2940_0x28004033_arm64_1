package com.tencent.mm.plugin.multitalk.ilinkservice;

/* loaded from: classes10.dex */
public class h4 implements de5.j {

    /* renamed from: d, reason: collision with root package name */
    public final Runnable f140801d;

    public h4(Runnable runnable) {
        this.f140801d = runnable;
    }

    @Override // de5.f
    public boolean a() {
        return false;
    }

    @Override // de5.h, de5.g
    public String getKey() {
        return "IlinkNoLoggingRunnable";
    }

    @Override // java.lang.Runnable
    public void run() {
        Runnable runnable = this.f140801d;
        if (runnable != null) {
            runnable.run();
        }
    }
}
