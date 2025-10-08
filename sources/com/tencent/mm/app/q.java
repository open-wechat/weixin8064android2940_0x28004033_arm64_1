package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51116d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f51117e;

    public q(t tVar, String str) {
        this.f51117e = tVar;
        this.f51116d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f51117e.f51174e.f51192c.f51246n) {
            return;
        }
        this.f51117e.f51174e.f51191b.a(true, this.f51116d);
    }
}
