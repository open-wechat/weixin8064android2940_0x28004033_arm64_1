package com.tencent.mm.plugin.finder.live.plugin;

/* loaded from: classes3.dex */
public final class nk implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rk f107576d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f107577e;

    public nk(rk rkVar, int i16) {
        this.f107576d = rkVar;
        this.f107577e = i16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.f107576d.f108135u.b(this.f107577e);
    }
}
