package com.tencent.mm.plugin.appbrand.service;

/* loaded from: classes6.dex */
public final class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.appbrand.jsruntime.t f83476d;

    public c(com.tencent.mm.plugin.appbrand.jsruntime.t tVar) {
        this.f83476d = tVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f83476d.destroy();
    }
}
