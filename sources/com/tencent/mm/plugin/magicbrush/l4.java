package com.tencent.mm.plugin.magicbrush;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;

/* loaded from: classes8.dex */
public final class l4 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MBAppBrandAdaptor f139323d;

    /* renamed from: e */
    public final /* synthetic */ HashSet f139324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l4(MBAppBrandAdaptor mBAppBrandAdaptor, HashSet hashSet) {
        super(0);
        this.f139323d = mBAppBrandAdaptor;
        this.f139324e = hashSet;
    }

    @Override // di5.a
    public Object invoke() throws IllegalAccessException, InstantiationException {
        boolean zB = kotlin.jvm.internal.o.b(this.f139323d.f139123h, "MagicPlayable");
        HashSet hashSet = this.f139324e;
        if (zB) {
            int iC = ph5.b1.c(ph5.d0.q(hashSet, 10));
            if (iC < 16) {
                iC = 16;
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap(iC);
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                Object objNewInstance = Class.forName((String) it.next()).newInstance();
                kotlin.jvm.internal.o.e(objNewInstance, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandJsApi");
                com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var = (com.tencent.mm.plugin.appbrand.jsapi.j0) objNewInstance;
                linkedHashMap.put(j0Var.k(), j0Var);
            }
            List listI = ph5.c0.i(new com.tencent.mm.plugin.appbrand.jsapi.file.o1(), new com.tencent.mm.plugin.appbrand.jsapi.file.n1());
            int iC2 = ph5.b1.c(ph5.d0.q(listI, 10));
            LinkedHashMap linkedHashMap2 = new LinkedHashMap(iC2 >= 16 ? iC2 : 16);
            for (Object obj : listI) {
                linkedHashMap2.put(((com.tencent.mm.plugin.appbrand.jsapi.j0) obj).k(), obj);
            }
            return ph5.c1.l(linkedHashMap, linkedHashMap2);
        }
        int iC3 = ph5.b1.c(ph5.d0.q(hashSet, 10));
        if (iC3 < 16) {
            iC3 = 16;
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap(iC3);
        Iterator it5 = hashSet.iterator();
        while (it5.hasNext()) {
            Object objNewInstance2 = Class.forName((String) it5.next()).newInstance();
            kotlin.jvm.internal.o.e(objNewInstance2, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.jsapi.AppBrandJsApi");
            com.tencent.mm.plugin.appbrand.jsapi.j0 j0Var2 = (com.tencent.mm.plugin.appbrand.jsapi.j0) objNewInstance2;
            linkedHashMap3.put(j0Var2.k(), j0Var2);
        }
        ((xr.k) ((yr.n3) bv4.n0.c(yr.n3.class))).getClass();
        ((xr.k) ((yr.n3) bv4.n0.c(yr.n3.class))).getClass();
        ((xr.k) ((yr.n3) bv4.n0.c(yr.n3.class))).getClass();
        List listI2 = ph5.c0.i(new com.tencent.mm.plugin.appbrand.jsapi.file.w1(), new com.tencent.mm.plugin.appbrand.jsapi.file.x1(), new com.tencent.mm.plugin.appbrand.jsapi.file.f0(), new com.tencent.mm.plugin.appbrand.jsapi.file.h0(), new com.tencent.mm.plugin.appbrand.jsapi.file.j0(), new com.tencent.mm.plugin.appbrand.jsapi.file.q1(), new com.tencent.mm.plugin.appbrand.jsapi.file.o1(), new com.tencent.mm.plugin.appbrand.jsapi.file.d2(), new com.tencent.mm.plugin.appbrand.jsapi.file.c1(), new com.tencent.mm.plugin.appbrand.jsapi.file.m1(), new com.tencent.mm.plugin.appbrand.jsapi.file.u1(), new com.tencent.mm.plugin.appbrand.jsapi.file.x(), new com.tencent.mm.plugin.appbrand.jsapi.file.a2(), new com.tencent.mm.plugin.appbrand.jsapi.file.l0(), new com.tencent.mm.plugin.appbrand.jsapi.file.d0(), new com.tencent.mm.plugin.appbrand.jsapi.file.n1(), new com.tencent.mm.plugin.appbrand.jsapi.file.c2(), new com.tencent.mm.plugin.appbrand.jsapi.file.b1(), new com.tencent.mm.plugin.appbrand.jsapi.file.l1(), new com.tencent.mm.plugin.appbrand.jsapi.file.t1(), new com.tencent.mm.plugin.appbrand.jsapi.file.w(), new com.tencent.mm.plugin.appbrand.jsapi.file.z1(), new com.tencent.mm.plugin.appbrand.jsapi.file.k0(), new com.tencent.mm.plugin.appbrand.jsapi.file.c0(), new com.tencent.mm.plugin.appbrand.jsapi.file.b2(), new com.tencent.mm.plugin.appbrand.jsapi.file.p1(), new com.tencent.mm.plugin.appbrand.jsapi.file.a0(), new com.tencent.mm.plugin.appbrand.jsapi.file.b0(), new com.tencent.mm.plugin.appbrand.jsapi.file.r1(), new com.tencent.mm.plugin.appbrand.jsapi.file.s1(), new com.tencent.mm.plugin.appbrand.jsapi.file.y(), new com.tencent.mm.plugin.appbrand.jsapi.file.z(), new com.tencent.mm.plugin.appbrand.jsapi.file.j1(), new com.tencent.mm.plugin.appbrand.jsapi.file.k1(), new com.tencent.mm.plugin.appbrand.jsapi.u5(), new r61.h(), new r61.p(), new v23.a());
        int iC4 = ph5.b1.c(ph5.d0.q(listI2, 10));
        LinkedHashMap linkedHashMap4 = new LinkedHashMap(iC4 >= 16 ? iC4 : 16);
        for (Object obj2 : listI2) {
            linkedHashMap4.put(((com.tencent.mm.plugin.appbrand.jsapi.j0) obj2).k(), obj2);
        }
        return ph5.c1.l(linkedHashMap3, linkedHashMap4);
    }
}
