package com.tencent.mm.ui.chatting.gallery;

import java.util.HashMap;
import wq4.hf4;

/* loaded from: classes3.dex */
public final class ra {

    /* renamed from: a, reason: collision with root package name */
    public static final ra f189311a = new ra();

    /* renamed from: b, reason: collision with root package name */
    public static final HashMap f189312b = new HashMap();

    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a(java.lang.String r6) {
        /*
            r5 = this;
            java.lang.String r0 = "key"
            kotlin.jvm.internal.o.g(r6, r0)
            nt0.k2 r0 = nt0.k2.d()
            r1 = 1
            nt0.i2 r6 = r0.c(r6, r1)
            java.lang.String r0 = "PlayUrl"
            java.lang.String r1 = ""
            java.lang.String r0 = r6.f(r0, r1)
            java.lang.String r1 = "SaveTime"
            boolean r2 = android.text.TextUtils.isEmpty(r1)
            if (r2 != 0) goto L31
            java.util.Map r6 = r6.f314265a
            nt0.h2 r6 = (nt0.h2) r6
            java.lang.Object r6 = r6.get(r1)
            boolean r1 = r6 instanceof java.lang.Long
            if (r1 == 0) goto L31
            java.lang.Long r6 = (java.lang.Long) r6
            long r1 = r6.longValue()
            goto L33
        L31:
            r1 = 0
        L33:
            long r3 = java.lang.System.currentTimeMillis()
            long r3 = r3 - r1
            long r1 = java.lang.Math.abs(r3)
            r3 = 3600000(0x36ee80, double:1.7786363E-317)
            int r6 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r6 <= 0) goto L45
            r6 = 0
            return r6
        L45:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.gallery.ra.a(java.lang.String):java.lang.String");
    }

    public final hf4 b(String key) {
        kotlin.jvm.internal.o.g(key, "key");
        com.tencent.mm.sdk.platformtools.r4 r4VarM = com.tencent.mm.sdk.platformtools.r4.M("MpShareVideoPlayInfo");
        hf4 hf4Var = new hf4();
        hf4Var.f400765g = r4VarM.n(key.concat("VideoSize"), 0);
        hf4Var.f400763e = r4VarM.n(key.concat("block"), 0);
        hf4Var.f400764f = r4VarM.t(key.concat("errMsg"), "");
        return hf4Var;
    }
}
