package com.tencent.mm.plugin.appbrand.report;

import android.os.Build;
import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.LinkedList;
import java.util.concurrent.TimeUnit;
import wq4.j07;
import wq4.k07;
import wq4.kd5;
import wq4.q07;

/* loaded from: classes8.dex */
public final class g0 implements a3 {

    /* renamed from: d */
    public static e4 f82775d;

    /* renamed from: a */
    public static final g0 f82772a = new g0();

    /* renamed from: b */
    public static final long f82773b = TimeUnit.SECONDS.toMillis(30);

    /* renamed from: c */
    public static final LinkedList f82774c = new LinkedList();

    /* renamed from: e */
    public static final Object f82776e = new Object();

    @Override // com.tencent.mm.plugin.appbrand.report.a3
    public void a(q07 q07Var) {
        int size;
        if (q07Var == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AppBrandIDKeyBatchReportNew", "writeIDKeyData type:" + q07Var.f407876d, null);
        LinkedList linkedList = f82774c;
        synchronized (linkedList) {
            linkedList.addLast(q07Var);
            size = linkedList.size();
        }
        if (size >= 50) {
            c("writeIDKeyData", true);
            return;
        }
        synchronized (f82776e) {
            e4 e4Var = f82775d;
            if (e4Var != null) {
                if (e4Var.e()) {
                }
            }
            e4 e4Var2 = new e4("Luggage.AppBrandIDKeyBatchReportNew", (d4) new f0(), true);
            long j16 = f82773b;
            e4Var2.c(j16, j16);
            f82775d = e4Var2;
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.report.a3
    public void b(String str, int i16) {
    }

    public final boolean c(String reason, boolean z16) {
        LinkedList linkedList;
        kotlin.jvm.internal.o.g(reason, "reason");
        if (z16) {
            synchronized (f82776e) {
                e4 e4Var = f82775d;
                if (e4Var != null) {
                    e4Var.d();
                }
                f82775d = null;
            }
        }
        LinkedList linkedList2 = f82774c;
        synchronized (linkedList2) {
            linkedList = new LinkedList(linkedList2);
            linkedList2.clear();
        }
        com.tencent.mm.sdk.platformtools.m2.j("Luggage.AppBrandIDKeyBatchReportNew", "reportNow, reason=" + reason + ", reportList.size=" + linkedList.size(), null);
        if (linkedList.isEmpty()) {
            return false;
        }
        j07 j07Var = new j07();
        kd5 kd5Var = new kd5();
        kd5Var.f403059d = Build.MANUFACTURER;
        kd5Var.f403060e = 2;
        oh5.g gVar = c0.f82737a;
        kd5Var.f403061f = (String) ((oh5.n) c0.f82738b).getValue();
        Object value = ((oh5.n) c0.f82737a).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        kd5Var.f403062g = (String) value;
        kd5Var.f403063h = com.tencent.mm.sdk.platformtools.a3.f181964e.getDisplayMetrics().widthPixels;
        kd5Var.f403064i = com.tencent.mm.sdk.platformtools.a3.f181964e.getDisplayMetrics().heightPixels;
        kd5Var.f403065m = (String) ((oh5.n) c0.f82740d).getValue();
        kd5Var.f403066n = (String) ((oh5.n) c0.f82739c).getValue();
        kd5Var.f403067o = com.tencent.mm.sdk.platformtools.a3.f181964e.getConfiguration().locale.getLanguage();
        j07Var.f402024e = kd5Var;
        j07Var.f402023d.addAll(linkedList);
        ((e65.q) ((com.tencent.mm.plugin.appbrand.networking.c0) uc.f.a(com.tencent.mm.plugin.appbrand.networking.c0.class)).z0("/cgi-bin/mmbiz-bin/wxausrevent/wxaappidkeybatchreport", null, j07Var, k07.class).b(new d0(reason, linkedList))).p(new e0(reason, linkedList));
        return true;
    }
}
