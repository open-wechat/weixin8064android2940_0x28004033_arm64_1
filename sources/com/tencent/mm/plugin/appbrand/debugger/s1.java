package com.tencent.mm.plugin.appbrand.debugger;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.w4;
import wq4.hr6;

/* loaded from: classes8.dex */
public abstract class s1 {

    /* renamed from: a, reason: collision with root package name */
    public static int f73405a = -1;

    public static int a() {
        Context context = a3.f181960a;
        if (!w4.s(context)) {
            return 0;
        }
        if (w4.o(context)) {
            return 1;
        }
        if (w4.p(context)) {
            return 2;
        }
        if (w4.q(context)) {
            return 3;
        }
        return w4.i(context) == 0 ? 4 : 5;
    }

    public static void b(hr6 hr6Var, z0 z0Var) {
        if (z0Var != null) {
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() - z0Var.f73426b);
            com.tencent.mm.plugin.appbrand.profile.c cVar = (com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true);
            Integer numValueOf = Integer.valueOf(iCurrentTimeMillis);
            Integer numValueOf2 = Integer.valueOf(z0Var.f73425a);
            Integer numValueOf3 = Integer.valueOf(hr6Var.computeSize());
            int iG = f73405a;
            if (iG < 0) {
                iG = w4.g(a3.f181960a);
                f73405a = iG;
            }
            ((q91.d) cVar).c(15190, numValueOf, numValueOf2, numValueOf3, 0, "", "", Integer.valueOf(iG), Integer.valueOf(a()));
        }
    }
}
