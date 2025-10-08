package com.tencent.mm.plugin.appbrand;

import android.util.SparseIntArray;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;
import com.tencent.mm.plugin.appbrand.report.AppBrandStatObject;
import java.util.LinkedHashMap;

/* loaded from: classes8.dex */
public abstract class l {

    /* renamed from: a */
    public static final LinkedHashMap f79339a = new j();

    /* renamed from: b */
    public static final LinkedHashMap f79340b = new LinkedHashMap();

    /* renamed from: c */
    public static final SparseIntArray f79341c = new SparseIntArray();

    public static void a(k6 k6Var) {
        boolean zIsEmpty;
        boolean z16;
        if (com.tencent.mm.sdk.platformtools.x8.K0(k6Var.f70470m)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandBridge", "clearRuntime with nil appId", null);
            return;
        }
        LinkedHashMap linkedHashMap = f79340b;
        synchronized (linkedHashMap) {
            k6 k6Var2 = (k6) linkedHashMap.get(k6Var.f70470m);
            if (k6Var2 == null || k6Var2 == k6Var) {
                linkedHashMap.remove(k6Var.f70470m);
                f79339a.remove(k6Var.f70470m);
            } else {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandBridge", "clearRuntime with mismatch instance, stack %s", com.tencent.mm.sdk.platformtools.c4.c(new Throwable()));
            }
            f79341c.delete(k6Var.hashCode());
            zIsEmpty = linkedHashMap.isEmpty();
            z16 = zIsEmpty ? true : !f();
        }
        if (zIsEmpty) {
            rd5.u0 u0Var = rd5.t0.f344539d;
            k kVar = new k();
            rd5.t0 t0Var = (rd5.t0) u0Var;
            t0Var.getClass();
            t0Var.z(kVar, 1000L, false);
        }
        if (com.tencent.mm.sdk.platformtools.a3.m() && z16) {
            com.tencent.xweb.z2.A(true);
        }
    }

    public static k6 b(String str) {
        k6 k6Var;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return null;
        }
        LinkedHashMap linkedHashMap = f79340b;
        synchronized (linkedHashMap) {
            k6Var = (k6) linkedHashMap.get(str);
        }
        return k6Var;
    }

    public static int c() {
        int size;
        LinkedHashMap linkedHashMap = f79340b;
        synchronized (linkedHashMap) {
            size = linkedHashMap.size();
        }
        return size;
    }

    public static AppBrandStatObject d(String str) {
        k6 k6VarB = b(str);
        if (k6VarB == null) {
            return null;
        }
        return k6VarB.H1();
    }

    public static AppBrandSysConfigWC e(String str) {
        k6 k6VarB = b(str);
        if (k6VarB == null) {
            return null;
        }
        return k6VarB.i0();
    }

    public static boolean f() {
        LinkedHashMap linkedHashMap = f79340b;
        synchronized (linkedHashMap) {
            for (k6 k6Var : linkedHashMap.values()) {
                if (k6Var != null && !k6Var.L1()) {
                    return true;
                }
            }
            return false;
        }
    }

    public static void g(k6 k6Var) {
        boolean zF;
        if (com.tencent.mm.sdk.platformtools.x8.K0(k6Var.f70470m)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppBrandBridge", "setRuntime with nil appId", null);
            return;
        }
        LinkedHashMap linkedHashMap = f79340b;
        synchronized (linkedHashMap) {
            int size = linkedHashMap.size();
            boolean z16 = linkedHashMap.put(k6Var.f70470m, k6Var) != k6Var;
            f79339a.put(k6Var.f70470m, k6Var);
            if (z16) {
                f79341c.put(k6Var.hashCode(), size);
                zF = f();
            } else {
                zF = false;
            }
        }
        if (com.tencent.mm.sdk.platformtools.a3.m() && zF) {
            com.tencent.xweb.z2.A(false);
        }
        if (k6Var.a0() != null) {
            com.tencent.mm.plugin.appbrand.report.t0.a(k6Var.f70470m, k6Var.a0().f28816z);
        }
    }
}
