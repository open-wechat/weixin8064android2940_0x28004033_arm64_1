package com.tencent.mm.plugin.appbrand.launching;

import com.tencent.mm.plugin.appbrand.appcache.WxaPkgLoadProgress;
import wq4.l53;

/* loaded from: classes8.dex */
public final class f4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ q4 f79722a;

    public f4(q4 q4Var) {
        this.f79722a = q4Var;
    }

    public static final void a(f4 f4Var, WxaPkgLoadProgress wxaPkgLoadProgress) {
        q4 q4Var = f4Var.f79722a;
        ((k4) q4Var.f80195i).invoke(wxaPkgLoadProgress);
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WxaPkgLoadProgress wxaPkgLoadProgress2 = q4Var.f80203q;
        if (wxaPkgLoadProgress2 == null && wxaPkgLoadProgress.f71034e > 0) {
            q4Var.f80203q = wxaPkgLoadProgress;
            q4Var.f80204r = jCurrentTimeMillis;
            return;
        }
        if (q4Var.f80202p && wxaPkgLoadProgress2 != null) {
            long j16 = wxaPkgLoadProgress.f71034e - wxaPkgLoadProgress2.f71034e;
            if (jCurrentTimeMillis - q4Var.f80204r <= 0) {
                return;
            }
            q4Var.f80205s = fi5.d.c((j16 / r0) * 1000);
            if (com.tencent.mm.sdk.platformtools.m2.g() <= 0) {
                fi5.d.b((q4Var.f80205s / 1024.0f) / 1024.0f);
            }
        }
    }

    public static final void b(f4 f4Var, k11.c cVar, com.tencent.mm.plugin.appbrand.appcache.fa faVar, l53 l53Var) {
        y5 y5Var;
        k11.c cVar2 = k11.c.OK;
        q4 q4Var = f4Var.f79722a;
        if (cVar2 != cVar) {
            di5.p pVar = q4Var.f80194h;
            y5[] y5VarArrValues = y5.values();
            int length = y5VarArrValues.length;
            int i16 = 0;
            while (true) {
                if (i16 >= length) {
                    y5Var = y5.f80527e;
                    break;
                }
                y5Var = y5VarArrValues[i16];
                if (y5Var.f80537d == cVar.f285576d) {
                    break;
                } else {
                    i16++;
                }
            }
            ((j4) pVar).invoke(y5Var, null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.CommonPkgFetcher", "onPkgUpdateResult, request:" + q4Var.f80188b + ", resp{is_patch:" + l53Var.f403755i + ", is_zstd:" + l53Var.f403756m + '}', null);
        di5.l lVar = q4Var.f80193g;
        i4 i4Var = i4.f79794a;
        m6 m6Var = q4Var.f80188b;
        kotlin.jvm.internal.o.d(faVar);
        String filePath = faVar.f71151a;
        kotlin.jvm.internal.o.f(filePath, "filePath");
        ((l4) lVar).invoke(i4Var.a(m6Var, filePath, l53Var.f403752f, l53Var.f403754h, p6.f80008a));
    }
}
