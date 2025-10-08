package com.tencent.mm.plugin.finder.assist;

import com.tencent.mm.plugin.finder.storage.a20;
import java.util.HashMap;
import nt0.kc;
import wq4.mj6;
import wq4.zt0;

/* loaded from: classes7.dex */
public final class p8 {

    /* renamed from: d */
    public static int f96990d;

    /* renamed from: a */
    public static final p8 f96987a = new p8();

    /* renamed from: b */
    public static final HashMap f96988b = new HashMap();

    /* renamed from: c */
    public static final HashMap f96989c = new HashMap();

    /* renamed from: e */
    public static final oh5.g f96991e = oh5.h.a(o8.f96965d);

    public final mj6 a(String str) {
        mj6 mj6Var;
        StringBuilder sb6 = new StringBuilder("getPreviewInfo " + str + ' ');
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119075j1).getValue()).p()).intValue() == 1) {
            sb6.append("from lru");
            k8 k8Var = (k8) c().b(str);
            mj6Var = k8Var != null ? k8Var.f96844a : null;
        } else {
            mj6Var = (mj6) f96988b.get(str);
        }
        StringBuilder sb7 = new StringBuilder(" result=");
        sb7.append(mj6Var != null ? mj6Var.hashCode() : 0);
        sb6.append(sb7.toString());
        com.tencent.mm.sdk.platformtools.m2.j("FinderWxProfileManager", sb6.toString(), null);
        return mj6Var;
    }

    public final Integer b(String str) {
        Integer num;
        StringBuilder sb6 = new StringBuilder("getRequestTime " + str + ' ');
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119075j1).getValue()).p()).intValue() == 1) {
            sb6.append("from lru");
            k8 k8Var = (k8) c().b(str);
            num = k8Var != null ? k8Var.f96845b : null;
        } else {
            num = (Integer) f96989c.get(str);
        }
        sb6.append(" result=" + num);
        com.tencent.mm.sdk.platformtools.m2.j("FinderWxProfileManager", sb6.toString(), null);
        return num;
    }

    public final com.tencent.mm.sdk.platformtools.c0 c() {
        return (com.tencent.mm.sdk.platformtools.c0) ((oh5.n) f96991e).getValue();
    }

    public final mj6 d(String str, String str2, c65.b bVar, pp2.m4 m4Var, pp2.m4 m4Var2, boolean z16, int i16, int i17, zt0 zt0Var) {
        ma5.g gVarJ;
        Integer numB;
        if (str == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            if (m4Var2 == null) {
                return null;
            }
            m4Var2.a(-1000);
            return null;
        }
        if (kc.e() - (z16 ? 0 : (kotlin.jvm.internal.o.b(str, nt0.w1.s()) || (numB = b(str)) == null) ? 0 : numB.intValue()) > f96990d) {
            if (bVar != null) {
                gVarJ = new g32.q3(str, i16, "", i17, str2, zt0Var).j();
                gVarJ.m(bVar);
            } else {
                gVarJ = new g32.q3(str, i16, "", i17, str2, zt0Var).j();
            }
            gVarJ.K(new l8(str, m4Var, m4Var2));
        }
        return a(str);
    }

    public final void f(String str, int i16) {
        a20 a20Var = a20.f118939a;
        if (((Number) ((o32.g) ((oh5.n) a20.f119075j1).getValue()).p()).intValue() != 1) {
            f96989c.put(str, Integer.valueOf(i16));
            return;
        }
        k8 k8Var = (k8) c().b(str);
        if (k8Var == null) {
            k8Var = new k8(null, null);
        }
        com.tencent.mm.sdk.platformtools.c0 c0VarC = c();
        k8Var.f96845b = Integer.valueOf(i16);
        c0VarC.d(str, k8Var);
    }
}
