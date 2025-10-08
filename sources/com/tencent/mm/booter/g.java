package com.tencent.mm.booter;

import com.google.android.gms.measurement.AppMeasurement;
import com.tencent.mm.vfs.r6;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CoreService f60460d;

    public g(CoreService coreService) {
        this.f60460d = coreService;
    }

    @Override // java.lang.Runnable
    public void run() {
        l lVar = CoreService.f60326v;
        this.f60460d.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.CoreService", "initOther", null);
        l lVar2 = CoreService.f60326v;
        if (lVar2 != null) {
            ((com.tencent.mm.app.l0) lVar2).a(com.tencent.mm.sdk.platformtools.a3.f181960a);
            com.tencent.mm.app.l0 l0Var = (com.tencent.mm.app.l0) CoreService.f60326v;
            l0Var.getClass();
            r6 r6Var = new r6(com.tencent.mm.sdk.platformtools.a3.f181960a.getFilesDir(), AppMeasurement.CRASH_ORIGIN);
            com.tencent.mm.app.l0.f50909h = r6Var.o();
            if (!r6Var.m()) {
                r6Var.H();
            }
            if (l0Var.f50915f == null) {
                com.tencent.mm.app.k0 k0Var = new com.tencent.mm.app.k0(com.tencent.mm.app.l0.f50909h);
                l0Var.f50915f = k0Var;
                k0Var.startWatching();
            }
            l0Var.f50913d.postDelayed(l0Var.f50914e, 3600000L);
        }
    }
}
