package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class r implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51147d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f51148e;

    public r(t tVar, String str) {
        this.f51148e = tVar;
        this.f51147d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f51148e.f51174e.f51192c.f51246n && this.f51148e.f51173d.remove(this.f51147d)) {
            this.f51148e.f51174e.f51191b.a(false, this.f51147d);
        } else {
            this.f51148e.f51174e.f51192c.f51241f = null;
            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.AppForegroundDelegate", "[PAUSED] delay to check background in stop!", null);
        }
    }
}
