package com.tencent.mm.plugin.appbrand.task;

/* loaded from: classes5.dex */
public final class n0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f83896d;

    public n0(di5.l lVar) {
        this.f83896d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f83896d.invoke("timeout");
    }
}
