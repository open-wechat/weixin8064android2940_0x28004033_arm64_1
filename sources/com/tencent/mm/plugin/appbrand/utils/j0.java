package com.tencent.mm.plugin.appbrand.utils;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.AppBrandRuntime;
import com.tencent.mm.plugin.appbrand.AppBrandRuntimeWCAccessible;
import com.tencent.mm.plugin.appbrand.config.AppBrandSysConfigWC;

/* loaded from: classes8.dex */
public final class j0 implements ib1.n0 {
    public final int a(com.tencent.mm.plugin.appbrand.jsapi.l lVar) {
        kotlin.jvm.internal.o.e(lVar, "null cannot be cast to non-null type com.tencent.mm.plugin.appbrand.AppBrandComponentWxaShared");
        com.tencent.mm.plugin.appbrand.y yVar = (com.tencent.mm.plugin.appbrand.y) lVar;
        AppBrandRuntime runtime = yVar.getRuntime();
        h21.o0 o0VarI0 = runtime != null ? runtime.i0() : null;
        AppBrandSysConfigWC appBrandSysConfigWC = o0VarI0 instanceof AppBrandSysConfigWC ? (AppBrandSysConfigWC) o0VarI0 : null;
        int i16 = appBrandSysConfigWC != null ? appBrandSysConfigWC.f72918w1 : 0;
        return i16 <= 0 ? AppBrandRuntimeWCAccessible.e(yVar.getRuntime()) ? yt4.g0.N.f439617e : yt4.g0.M.f439617e : i16;
    }

    public boolean b(Context context, com.tencent.mm.plugin.appbrand.jsapi.l component, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(component, "component");
        int iA = a(component);
        yt4.i0 i0VarPa = ((yt4.e1) ((yt4.n0) bv4.n0.c(yt4.n0.class))).Pa(context, str, iA);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrandPermissionDelegateLogic", "isPermissionGranted permission: business:" + iA + ' ' + str + " ret:" + i0VarPa, null);
        return i0VarPa == yt4.i0.GRANTED;
    }

    /* JADX WARN: Removed duplicated region for block: B:32:0x0025  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x009a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void c(android.app.Activity r20, com.tencent.mm.plugin.appbrand.jsapi.l r21, java.lang.String r22, ib1.m0 r23) {
        /*
            Method dump skipped, instructions count: 282
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.utils.j0.c(android.app.Activity, com.tencent.mm.plugin.appbrand.jsapi.l, java.lang.String, ib1.m0):void");
    }
}
