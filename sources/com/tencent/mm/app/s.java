package com.tencent.mm.app;

/* loaded from: classes11.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f51164d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t f51165e;

    public s(t tVar, String str) {
        this.f51165e = tVar;
        this.f51164d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (this.f51165e.f51174e.f51192c.f51246n) {
            this.f51165e.f51174e.f51191b.a(false, this.f51164d);
        }
    }
}
