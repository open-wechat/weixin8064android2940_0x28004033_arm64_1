package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes8.dex */
public class z0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Runnable f72253d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ru0.e f72254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f72255f;

    public z0(c1 c1Var, Runnable runnable, ru0.e eVar) {
        this.f72255f = c1Var;
        this.f72253d = runnable;
        this.f72254e = eVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "locTimeOut isGettingLocation:%b", Boolean.valueOf(this.f72255f.f71993f));
        if (this.f72255f.f71993f) {
            this.f72253d.run();
            synchronized (this.f72255f) {
                this.f72255f.f71993f = false;
            }
            ru0.c cVar = this.f72255f.f71996i;
            if (cVar != null) {
                ((ru0.p) this.f72254e).k(cVar);
            }
        }
    }
}
