package com.tencent.mm.plugin.webview.model;

/* loaded from: classes6.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f172902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f172903e;

    public i(j jVar, boolean z16) {
        this.f172903e = jVar;
        this.f172902d = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean z16 = this.f172902d;
        j jVar = this.f172903e;
        if (z16) {
            k.a(jVar.f172917f, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlayLogic", "enableAutoPlay (true)", null);
        } else {
            k.a(jVar.f172917f, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AutoPlayLogic", "enableAutoPlay (false)", null);
        }
    }
}
