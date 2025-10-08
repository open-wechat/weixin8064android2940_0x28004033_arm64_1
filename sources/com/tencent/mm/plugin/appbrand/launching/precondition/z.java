package com.tencent.mm.plugin.appbrand.launching.precondition;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.appcache.lb;
import com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo;

/* loaded from: classes8.dex */
public abstract class z {
    /* JADX WARN: Removed duplicated region for block: B:109:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(java.lang.String r6, com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo r7, java.lang.String r8, com.tencent.mm.plugin.appbrand.appcache.lb r9) {
        /*
            Method dump skipped, instructions count: 310
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.appbrand.launching.precondition.z.a(java.lang.String, com.tencent.mm.plugin.appbrand.config.WxaAttributes$WxaVersionInfo, java.lang.String, com.tencent.mm.plugin.appbrand.appcache.lb):boolean");
    }

    public static /* synthetic */ boolean b(String str, WxaAttributes$WxaVersionInfo wxaAttributes$WxaVersionInfo, String str2, lb lbVar, int i16, Object obj) {
        if ((i16 & 8) != 0) {
            bv4.m mVarC = n0.c(lb.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            lbVar = (lb) mVarC;
        }
        return a(str, wxaAttributes$WxaVersionInfo, str2, lbVar);
    }
}
