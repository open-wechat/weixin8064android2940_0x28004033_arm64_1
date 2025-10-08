package com.tencent.mm.plugin.finder.extension.reddot;

import java.util.Map;
import tq4.lf;

/* loaded from: classes9.dex */
public final class w1 implements com.tencent.mm.plugin.newtips.model.g {

    /* renamed from: a */
    public final pp2.z8 f100183a;

    public w1(pp2.z8 redDotManager) {
        kotlin.jvm.internal.o.g(redDotManager, "redDotManager");
        this.f100183a = redDotManager;
    }

    public final boolean a(long j16, Map map) {
        int iO = map.containsKey(".sysmsg.newtips.control.android_min_clientversion") ? com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.newtips.control.android_min_clientversion"), 0) : 0;
        int iO2 = map.containsKey(".sysmsg.newtips.control.android_max_clientversion") ? com.tencent.mm.sdk.platformtools.x8.O((String) map.get(".sysmsg.newtips.control.android_max_clientversion"), Integer.MAX_VALUE) : 0;
        int i16 = lf.f366626g;
        if (i16 >= iO && i16 <= iO2) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.s("Finder.NewTipsTransform", "tipsId=%s, checkValidClientVersion client not match(%s, %s) %s", Long.valueOf(j16), Integer.valueOf(iO), Integer.valueOf(iO2), Integer.valueOf(lf.f366626g));
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:50:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.Map b(java.util.Map r5, long r6) {
        /*
            r4 = this;
            java.lang.String r0 = ".sysmsg.newtips.ext_info"
            java.lang.Object r5 = r5.get(r0)
            java.lang.String r5 = (java.lang.String) r5
            r0 = 1
            r1 = 0
            if (r5 == 0) goto L2b
            int r2 = r5.length()
            if (r2 <= 0) goto L14
            r2 = r0
            goto L15
        L14:
            r2 = 0
        L15:
            if (r2 == 0) goto L18
            goto L19
        L18:
            r5 = r1
        L19:
            if (r5 == 0) goto L2b
            java.lang.String r2 = "finder"
            java.util.Map r5 = com.tencent.mm.sdk.platformtools.da.c(r5, r2, r1)
            if (r5 == 0) goto L2b
            boolean r2 = r5.isEmpty()
            r2 = r2 ^ r0
            if (r2 == 0) goto L2b
            goto L2c
        L2b:
            r5 = r1
        L2c:
            if (r5 == 0) goto L56
            java.lang.String r2 = ".finder.reddot_type"
            java.lang.Object r2 = r5.get(r2)
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto L3d
            java.lang.Integer r2 = wk5.h0.g(r2)
            goto L3e
        L3d:
            r2 = r1
        L3e:
            if (r2 != 0) goto L41
            goto L56
        L41:
            int r2 = r2.intValue()
            if (r2 != r0) goto L56
            r2 = 40001001(0x2625de9, double:1.97631204E-316)
            int r0 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r0 == 0) goto L55
            r2 = 40001002(0x2625dea, double:1.9763121E-316)
            int r6 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
            if (r6 != 0) goto L56
        L55:
            return r5
        L56:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.extension.reddot.w1.b(java.util.Map, long):java.util.Map");
    }
}
