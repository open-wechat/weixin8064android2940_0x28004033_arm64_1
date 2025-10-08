package kk3;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes4.dex */
public final class j implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f290939d;

    public j(String str) {
        this.f290939d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        k kVar = k.f290941a;
        long jP = kVar.b().p("MediaReportTimeMs", -1L);
        int iSa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_media_clean_interval_day, 1);
        boolean z16 = System.currentTimeMillis() - jP > ((long) iSa) * 86400000;
        m2.j("MicroMsg.MediaFileReporter", "triggerDailyReport config:" + iSa + " enable:" + z16, null);
        if (z16) {
            if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_media_clean_report_enale, true)) {
                kVar.b().y("MediaReportTimeMs", System.currentTimeMillis());
                Set setV = kVar.b().v("MicroMsg.MediaFileReporter", new HashSet());
                kotlin.jvm.internal.o.f(setV, "decodeStringSet(...)");
                Iterator it = setV.iterator();
                while (it.hasNext()) {
                    r6[] r6VarArrE = new r6((String) it.next()).E();
                    if (r6VarArrE != null) {
                        for (r6 r6Var : r6VarArrE) {
                            k kVar2 = k.f290941a;
                            String strO = r6Var.o();
                            kotlin.jvm.internal.o.f(strO, "getAbsolutePath(...)");
                            kVar2.a(strO, 1, this.f290939d);
                        }
                    }
                }
            }
        }
    }
}
