package ho1;

import com.tencent.mm.plugin.appbrand.service.h4;
import java.security.NoSuchAlgorithmException;

/* loaded from: classes10.dex */
public final class p implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String[] f263709d;

    /* renamed from: e */
    public final /* synthetic */ v f263710e;

    /* renamed from: f */
    public final /* synthetic */ long f263711f;

    /* renamed from: g */
    public final /* synthetic */ jo1.f f263712g;

    public p(String[] strArr, v vVar, long j16, jo1.f fVar) {
        this.f263709d = strArr;
        this.f263710e = vVar;
        this.f263711f = j16;
        this.f263712g = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException, NoSuchAlgorithmException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "Start CleanAppBrand task", null);
        l0.g(1, null, 2, null);
        ((h4) bv4.n0.c(h4.class)).w9(ph5.v.f(this.f263709d));
        k0 k0Var = this.f263710e.f263734a;
        if (k0Var != null) {
            long j16 = this.f263711f;
            synchronized (k0Var) {
                k0Var.f263676c -= j16;
                k0Var.f263677d -= j16;
                long[] jArr = k0Var.f263685l;
                jArr[6] = jArr[6] - j16;
            }
        }
        this.f263710e.f263749p.y("clean_cache_appbrand2", this.f263711f);
        v vVar = this.f263710e;
        long j17 = this.f263711f;
        synchronized (vVar) {
            vVar.f263739f += j17;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CleanService", "CleanAppBrand task done", null);
        this.f263712g.a(oh5.f0.f319900a);
        v.d(this.f263710e, true, false, 2, null);
    }
}
