package com.tencent.mm.plugin.appbrand.app;

/* loaded from: classes5.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f70752d;

    public g0(di5.l lVar) {
        this.f70752d = lVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f70752d.invoke("MMHandlerThread.postToMainThread");
    }
}
