package gu;

import java.util.List;

/* loaded from: classes7.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f255948d;

    public j(boolean z16) {
        this.f255948d = z16;
    }

    @Override // java.lang.Runnable
    public final void run() {
        com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        com.tencent.mm.storage.p3 p3VarP = q3VarGa.p("notifymessage");
        StringBuilder sb6 = new StringBuilder("hy: cluster parent ref is ");
        sb6.append(p3VarP != null ? p3VarP.Z0() : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", sb6.toString(), null);
        int i16 = 0;
        if (kotlin.jvm.internal.o.b(p3VarP != null ? p3VarP.Z0() : null, "service_officialaccounts")) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(32325, "EcsBrandEntryErrReport", 0, "", Long.valueOf(System.currentTimeMillis()));
            q3VarGa.O("notifymessage");
        }
        if (this.f255948d) {
            k kVar = k.f255954a;
            if (kVar.d().getBoolean("key_mmkv_had_checked_place_top", false)) {
                return;
            }
            List<String> listC = kVar.c(f.f255901d);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "hy: place top brand service list size:" + listC.size(), null);
            if (!listC.isEmpty()) {
                for (String str : listC) {
                    com.tencent.mm.storage.q3 q3VarGa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
                    com.tencent.mm.storage.p3 p3VarP2 = q3VarGa2.p(str);
                    if (kotlin.jvm.internal.o.b(p3VarP2 != null ? p3VarP2.Z0() : null, "service_officialaccounts")) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "hy: releasing " + str + " outside", null);
                        i16++;
                        q3VarGa2.O(str);
                    } else {
                        StringBuilder sb7 = new StringBuilder("hy: ");
                        sb7.append(str);
                        sb7.append(" is placed-top but parent is ");
                        sb7.append(p3VarP2 != null ? p3VarP2.Z0() : null);
                        sb7.append(" so no need to remove parent");
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", sb7.toString(), null);
                    }
                }
                if (i16 > 0) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.c(32325, "EcsBrandReleasePlaceTop", Integer.valueOf(i16), "", Long.valueOf(System.currentTimeMillis()));
                }
            }
            k.f255954a.d().putBoolean("key_mmkv_had_checked_place_top", true);
        }
    }
}
