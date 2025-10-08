package com.tencent.mm.app;

/* loaded from: classes9.dex */
public class y3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vs4.a f51259d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f51260e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean[] f51261f;

    public y3(vs4.a aVar, String str, boolean[] zArr) {
        this.f51259d = aVar;
        this.f51260e = str;
        this.f51261f = zArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            ((rg0.s) this.f51259d).a(this.f51260e);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MMCrashReporter", th6, "callbackReset invoke failed.", new Object[0]);
        }
        synchronized (this.f51261f) {
            boolean[] zArr = this.f51261f;
            zArr[0] = false;
            zArr.notifyAll();
        }
    }
}
