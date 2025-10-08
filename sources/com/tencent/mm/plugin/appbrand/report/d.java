package com.tencent.mm.plugin.appbrand.report;

import com.tencent.mm.sdk.platformtools.q3;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.List;
import wq4.q7;
import wq4.r7;

/* loaded from: classes8.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public static final d f82743a;

    /* renamed from: b, reason: collision with root package name */
    public static final LinkedList f82744b;

    /* renamed from: c, reason: collision with root package name */
    public static final int f82745c;

    /* renamed from: d, reason: collision with root package name */
    public static final q3 f82746d;

    static {
        d dVar = new d();
        f82743a = dVar;
        f82744b = new LinkedList();
        f82745c = dVar.hashCode();
        f82746d = new q3("AppBrandCrossProcessSafeReporter$H", a.f82727d);
    }

    public static final void a(d dVar, q7 q7Var, String str) {
        dVar.getClass();
        List<r7> list = q7Var != null ? q7Var.f408078d : null;
        if (list == null) {
            list = ph5.p0.f327427d;
        }
        if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
            list.size();
        }
        for (r7 r7Var : list) {
            try {
                if (com.tencent.mm.sdk.platformtools.m2.g() <= 1) {
                    int i16 = r7Var.f408802d;
                }
                com.tencent.mm.plugin.report.service.g0.INSTANCE.d(r7Var.f408802d, r7Var.f408807i, r7Var.f408803e, r7Var.f408804f, r7Var.f408805g, r7Var.f408806h);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandCrossProcessSafeReporter", "reportMM logid=" + r7Var.f408802d + ", e=" + e16, null);
            }
        }
    }

    public static final void f(boolean z16) {
        q7 q7Var;
        LinkedList linkedList = f82744b;
        synchronized (linkedList) {
            q7Var = new q7();
            q7Var.f408078d.addAll(linkedList);
            linkedList.clear();
        }
        f82743a.g(q7Var, z16);
    }

    public final void b(int i16, Object... vals) {
        kotlin.jvm.internal.o.g(vals, "vals");
        String strW = com.tencent.mm.plugin.report.service.g0.INSTANCE.w(Arrays.copyOf(vals, vals.length));
        kotlin.jvm.internal.o.d(strW);
        c(i16, 0, false, false, false, strW);
    }

    public final void c(int i16, int i17, boolean z16, boolean z17, boolean z18, String vals) {
        q7 q7Var;
        kotlin.jvm.internal.o.g(vals, "vals");
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            com.tencent.mm.sdk.platformtools.m2.g();
            com.tencent.mm.plugin.report.service.g0.INSTANCE.d(i16, i17, vals, z16, z17, z18);
            return;
        }
        LinkedList linkedList = f82744b;
        synchronized (linkedList) {
            r7 r7Var = new r7();
            r7Var.f408802d = i16;
            r7Var.f408803e = vals;
            r7Var.f408804f = z16;
            r7Var.f408805g = z17;
            r7Var.f408806h = z18;
            r7Var.f408807i = i17;
            linkedList.add(r7Var);
            if (linkedList.size() >= 1000) {
                q7Var = new q7();
                q7Var.f408078d.addAll(linkedList);
                linkedList.clear();
            } else {
                q7Var = null;
            }
        }
        boolean z19 = false;
        if (q7Var != null && g(q7Var, false)) {
            z19 = true;
        }
        if (z19) {
            q3 q3Var = f82746d;
            int i18 = f82745c;
            q3Var.removeMessages(i18);
            q3Var.sendEmptyMessageDelayed(i18, 10000L);
            return;
        }
        q3 q3Var2 = f82746d;
        int i19 = f82745c;
        if (q3Var2.hasMessages(i19)) {
            return;
        }
        q3Var2.sendEmptyMessageDelayed(i19, 10000L);
    }

    public final void d(int i16, boolean z16, Object... vals) {
        kotlin.jvm.internal.o.g(vals, "vals");
        String strW = com.tencent.mm.plugin.report.service.g0.INSTANCE.w(Arrays.copyOf(vals, vals.length));
        kotlin.jvm.internal.o.d(strW);
        c(i16, 0, false, false, z16, strW);
    }

    public final void e(int i16, int i17, Object... vals) {
        kotlin.jvm.internal.o.g(vals, "vals");
        String strW = com.tencent.mm.plugin.report.service.g0.INSTANCE.w(Arrays.copyOf(vals, vals.length));
        kotlin.jvm.internal.o.d(strW);
        c(i16, i17, false, false, false, strW);
    }

    public final boolean g(q7 q7Var, boolean z16) {
        LinkedList linkedList = q7Var.f408078d;
        if (linkedList == null || linkedList.isEmpty()) {
            return false;
        }
        if (z16) {
            df0.a.d(q7Var, b.f82730a);
        } else {
            df0.a.c(q7Var, c.f82736d, null, 4, null);
        }
        return true;
    }
}
