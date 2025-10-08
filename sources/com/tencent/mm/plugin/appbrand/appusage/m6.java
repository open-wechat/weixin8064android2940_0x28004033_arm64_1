package com.tencent.mm.plugin.appbrand.appusage;

/* loaded from: classes8.dex */
public class m6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f72110d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f72111e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f72112f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Runnable f72113g;

    public m6(String str, String str2, int i16, Runnable runnable) {
        this.f72110d = str;
        this.f72111e = str2;
        this.f72112f = i16;
        this.f72113g = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        String str = this.f72111e;
        String str2 = this.f72110d;
        Runnable runnable = this.f72113g;
        try {
            if (rg0.j1.b().m()) {
                try {
                    n6.c(str2, str, this.f72112f);
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.AppBrand.RemoveUsageTask", e16, "doRemove username(%s), appId(%s)", str2, str);
                    if (runnable != null) {
                    }
                }
                if (runnable != null) {
                    runnable.run();
                }
            }
        } catch (Throwable th6) {
            if (runnable != null) {
                runnable.run();
            }
            throw th6;
        }
    }
}
