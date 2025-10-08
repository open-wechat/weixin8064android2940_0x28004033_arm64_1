package gu;

import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/* loaded from: classes7.dex */
public final class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f255895d;

    public e(boolean z16) {
        this.f255895d = z16;
    }

    @Override // java.lang.Runnable
    public final void run() throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        boolean z16;
        k.f255956c = true;
        boolean z17 = x8.f182599a;
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (!this.f255895d) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(32325, "EcsBrandEntryActive", 2, "", Long.valueOf(System.currentTimeMillis()));
            List<String> listC = k.f255954a.c(g.f255913d);
            com.tencent.mm.storage.q3 q3VarGa = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
            for (String str : listC) {
                com.tencent.mm.storage.p3 p3VarP = q3VarGa.p(str);
                if (kotlin.jvm.internal.o.b(p3VarP != null ? p3VarP.Z0() : null, "service_officialaccounts")) {
                    q3VarGa.O(str);
                }
            }
            q3VarGa.k("service_officialaccounts");
            k kVar = k.f255954a;
            kVar.d().putBoolean("key_mmkv_had_enable_brand_service_entry_2", false);
            com.tencent.mm.plugin.report.service.g0.INSTANCE.c(32325, "EcsBrandEntryActive", 3, "" + (SystemClock.elapsedRealtime() - jElapsedRealtime), Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "applyBrandServiceEntryEnable, expand finish, using " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
            kVar.d().putBoolean("key_mmkv_had_enable_brand_service_entry_2", false);
            kVar.d().putBoolean("key_mmkv_had_checked_place_top", false);
            k.f255956c = false;
            return;
        }
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.c(32325, "EcsBrandEntryActive", 0, "", Long.valueOf(System.currentTimeMillis()));
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        k kVar2 = k.f255954a;
        h0Var.f292782d = kVar2.c(d.f255890d);
        com.tencent.mm.storage.q3 q3VarGa2 = ((com.tencent.mm.plugin.messenger.foundation.u1) ((r53.i3) rg0.j1.s(r53.i3.class))).ga();
        h0Var.f292782d = k.a(kVar2, (List) h0Var.f292782d);
        if (!r11.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((Collection) h0Var.f292782d);
            ArrayList arrayList2 = new ArrayList();
            if (arrayList.size() > 3) {
                arrayList2.addAll(arrayList.subList(arrayList.size() - 3, arrayList.size()));
                arrayList.removeAll(ph5.n0.V0(arrayList2));
                z16 = false;
            } else {
                z16 = true;
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "applyBrandServiceEntryEnable, delayList:%d, batchList:%d", Integer.valueOf(arrayList2.size()), Integer.valueOf(arrayList.size()));
            q3VarGa2.S((String[]) arrayList.toArray(new String[0]), "service_officialaccounts", z16, true);
            q3VarGa2.b(5, q3VarGa2, "");
            rd5.u0 u0Var = rd5.t0.f344539d;
            c cVar = new c(q3VarGa2, arrayList2, h0Var);
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.t(cVar, 5000L, null);
            ((av.o) ((yt.a3) bv4.n0.c(yt.a3.class))).getClass();
            if (((g2) ((iu.j) bv4.n0.c(iu.j.class))).sa()) {
                ku.h.f294039a.a();
            }
            g0Var.c(32325, "EcsBrandEntryActive", 1, "" + (SystemClock.elapsedRealtime() - jElapsedRealtime), Long.valueOf(System.currentTimeMillis()));
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "applyBrandServiceEntryEnable, collect finish, using " + (SystemClock.elapsedRealtime() - jElapsedRealtime), null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BrandServiceEntryStrategy", "hy: no brand service account in conversation! no need to display entry", null);
            kVar2.d().putBoolean("key_mmkv_had_enable_brand_service_entry_2", true);
        }
        k.f255956c = false;
    }
}
