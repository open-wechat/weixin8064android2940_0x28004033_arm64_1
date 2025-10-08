package d73;

import rf4.g0;

/* loaded from: classes10.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f208559d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f208560e;

    public e(g gVar, int i16, int i17) {
        this.f208559d = i16;
        this.f208560e = i17;
    }

    @Override // java.lang.Runnable
    public void run() {
        g0.d(this.f208559d);
        if (g0.b() != null) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(17162, Integer.valueOf(this.f208560e), g0.b().f408635o, g0.b().f408634n, g0.b().f408636p);
        }
    }
}
