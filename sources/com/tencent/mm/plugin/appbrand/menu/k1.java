package com.tencent.mm.plugin.appbrand.menu;

import android.util.SparseArray;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes6.dex */
public class k1 {

    /* renamed from: a, reason: collision with root package name */
    public final SparseArray f81018a;

    public k1(h1 h1Var) {
        SparseArray sparseArray = new SparseArray();
        this.f81018a = sparseArray;
        sparseArray.put(2, new s0());
        sparseArray.put(12, new z());
        sparseArray.put(11, new i0());
        sparseArray.put(3, new k0());
        sparseArray.put(4, new m0());
        sparseArray.put(22, new y());
        sparseArray.put(39, new o0());
        sparseArray.put(23, new j0());
        sparseArray.put(24, new c());
        sparseArray.put(34, new r0());
        sparseArray.put(27, new b0());
        sparseArray.put(30, new h());
        sparseArray.put(0, new e());
        sparseArray.put(37, new kc1.z());
        sparseArray.put(38, new kc1.y());
        sparseArray.put(25, new x());
        sparseArray.put(26, new i());
        sparseArray.put(40, new m());
        sparseArray.put(28, new o());
        sparseArray.put(13, new a());
        sparseArray.put(29, new e0());
        sparseArray.put(31, new c0());
        sparseArray.put(32, new u());
        sparseArray.put(33, new w());
        sparseArray.put(35, new b());
        sparseArray.put(36, new p());
    }

    public static void a(List list, int i16, boolean z16, boolean z17) {
        t0 t0Var = new t0(i16, z16, (ba1.a) j1.f81011a.f81018a.get(i16));
        t0Var.f81031c = z17;
        list.add(t0Var);
    }

    public static long b(String str) {
        WxaMenuHelper$GetCopyPathMenuExpireTimeTask wxaMenuHelper$GetCopyPathMenuExpireTimeTask = new WxaMenuHelper$GetCopyPathMenuExpireTimeTask(str);
        wxaMenuHelper$GetCopyPathMenuExpireTimeTask.e();
        return wxaMenuHelper$GetCopyPathMenuExpireTimeTask.f80919g;
    }

    public static boolean c(t0 t0Var, String str, boolean z16) {
        if (t0Var != null) {
            return t0Var.f81032d.g(str);
        }
        m2.s("MicroMsg.AppBrand.WxaMenuHelper", "safeGetBoolean, menuInfo is null, key: " + str, null);
        return z16;
    }

    public static void d(t0 t0Var, String str, boolean z16) {
        if (t0Var != null) {
            t0Var.f81032d.j(str, z16);
            return;
        }
        m2.s("MicroMsg.AppBrand.WxaMenuHelper", "safeSetBoolean, menuInfo is null, key: " + str, null);
    }
}
