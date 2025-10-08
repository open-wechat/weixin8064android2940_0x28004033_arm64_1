package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes8.dex */
public class a1 implements ru0.c {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ru0.e f71972d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Runnable f71973e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c1 f71974f;

    public a1(c1 c1Var, ru0.e eVar, Runnable runnable) {
        this.f71974f = c1Var;
        this.f71972d = eVar;
        this.f71973e = runnable;
    }

    @Override // ru0.c
    public boolean onGetLocation(boolean z16, float f16, float f17, int i16, double d16, double d17, double d18) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "stop getLocation ", null);
        ((ru0.p) this.f71972d).k(this);
        this.f71974f.f71996i = null;
        if (!z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "getLocation fail", null);
            synchronized (this.f71974f) {
                this.f71974f.f71993f = false;
            }
            this.f71973e.run();
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "fLongitude:%f, fLatitude:%f, locType:%d, speed:%f, accuracy:%f, altitude:%f", Float.valueOf(f16), Float.valueOf(f17), Integer.valueOf(i16), Double.valueOf(d16), Double.valueOf(d17), Double.valueOf(d18));
        c1 c1Var = this.f71974f;
        AppBrandLocationInfo appBrandLocationInfo = c1Var.f71991d;
        appBrandLocationInfo.f71940d = f17;
        appBrandLocationInfo.f71941e = f16;
        appBrandLocationInfo.f71942f = i16;
        appBrandLocationInfo.f71943g = d16;
        appBrandLocationInfo.f71944h = d17;
        appBrandLocationInfo.f71945i = d18;
        ru0.e eVar = this.f71972d;
        appBrandLocationInfo.f71946m = ((ru0.p) eVar).f349611h;
        c1Var.f71992e = ((ru0.p) eVar).f();
        j0.f72074m.f71939i = this.f71974f.f71991d;
        zc1.k0.a().removeCallbacks(this.f71974f.f71994g);
        if (this.f71974f.f71993f) {
            this.f71973e.run();
        }
        synchronized (this.f71974f) {
            this.f71974f.f71993f = false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandHistoryLogic[collection]", "save Location to temp cache", null);
        return false;
    }
}
