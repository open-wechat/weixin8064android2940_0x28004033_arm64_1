package com.tencent.mm.plugin.appbrand.report;

import android.content.Context;

/* loaded from: classes8.dex */
public abstract class n2 {
    public static final int a(int i16) {
        int iPow = 0;
        for (int i17 = 0; i17 < 32 && i16 != 0; i17++) {
            int i18 = i16 & 1;
            if (i18 > 0) {
                iPow += i18 * ((int) Math.pow(10.0d, i17));
            }
            i16 /= 2;
        }
        return iPow;
    }

    public static final String b(Context context) {
        if (context == null) {
            context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        }
        x61.y yVarE = x61.z.E(context);
        String str = m2.f82828a[yVarE.ordinal()] == 1 ? "offline" : yVarE.f421008d;
        kotlin.jvm.internal.o.f(str, "let(...)");
        return str;
    }

    public static /* synthetic */ String c(Context context, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            context = null;
        }
        return b(context);
    }
}
