package com.tencent.mm.plugin.finder.service;

import com.tencent.mm.storage.f7;
import com.tencent.mm.storage.h7;
import dz0.w6;
import pp2.f5;

/* loaded from: classes9.dex */
public final class w0 implements f7 {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f118801d = oh5.h.a(v0.f118797d);

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f118802e = oh5.h.a(u0.f118783d);

    @Override // com.tencent.mm.storage.f7
    public int g0(com.tencent.mm.storage.d3 d3Var, boolean z16) {
        if (d3Var == null) {
            return -1;
        }
        String strH1 = d3Var.h1();
        if (strH1 == null || strH1.length() == 0) {
            return -1;
        }
        if (com.tencent.mm.storage.d3.O3(strH1)) {
            ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
            strH1 = m4.f118706a.h(strH1);
        } else {
            kotlin.jvm.internal.o.d(strH1);
        }
        return !(d3Var.Z == 2 || com.tencent.mm.storage.d3.N3(strH1) || com.tencent.mm.storage.d3.L3(strH1)) ? -1 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00a2  */
    @Override // com.tencent.mm.storage.f7
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.storage.d3 get(java.lang.String r8) throws java.lang.IllegalAccessException, java.io.IOException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            Method dump skipped, instructions count: 257
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.service.w0.get(java.lang.String):com.tencent.mm.storage.d3");
    }

    @Override // com.tencent.mm.storage.f7
    public void o0(h7 h7Var, com.tencent.mm.storage.d3 d3Var) {
    }
}
