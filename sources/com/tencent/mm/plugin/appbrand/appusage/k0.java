package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes8.dex */
public class k0 implements h21.k4 {

    /* renamed from: a */
    public final /* synthetic */ boolean f72087a;

    /* renamed from: b */
    public final /* synthetic */ Long f72088b;

    /* renamed from: c */
    public final /* synthetic */ Runnable f72089c;

    /* renamed from: d */
    public final /* synthetic */ l0 f72090d;

    public k0(l0 l0Var, boolean z16, Long l16, Runnable runnable) {
        this.f72090d = l0Var;
        this.f72087a = z16;
        this.f72088b = l16;
        this.f72089c = runnable;
    }

    @Override // h21.k4
    public void a() {
        if (this.f72087a) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandCommonUsedAppStorage", "ljd doNotify db", null);
            this.f72090d.doNotify("batch", 3, this.f72088b);
            Runnable runnable = this.f72089c;
            if (runnable != null) {
                runnable.run();
            }
        }
    }
}
