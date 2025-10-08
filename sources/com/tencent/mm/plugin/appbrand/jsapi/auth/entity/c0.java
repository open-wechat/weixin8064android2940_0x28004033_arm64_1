package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

/* loaded from: classes8.dex */
public final class c0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f75023d;

    public c0(l lVar) {
        this.f75023d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l lVar = this.f75023d;
        if (lVar != null) {
            lVar.onStart();
        }
    }
}
