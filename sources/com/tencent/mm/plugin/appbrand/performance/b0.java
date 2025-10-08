package com.tencent.mm.plugin.appbrand.performance;

import com.tencent.mm.plugin.appbrand.appcache.p7;
import com.tencent.mm.plugin.appbrand.appstorage.ICommLibReader;
import com.tencent.mm.plugin.appbrand.page.h7;
import com.tencent.mm.plugin.appbrand.report.i1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import eo.r0;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes8.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f82233d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c0 f82234e;

    public b0(c0 c0Var, long j16) {
        this.f82234e = c0Var;
        this.f82233d = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        String strA;
        c0 c0Var = this.f82234e;
        String str = c0Var.f82236a;
        c0Var.getClass();
        long j16 = this.f82233d;
        int i16 = j16 <= 60 ? 1 : (j16 <= 60 || j16 > 80) ? (j16 <= 80 || j16 > 100) ? (j16 <= 100 || j16 > 300) ? (j16 <= 300 || j16 > 600) ? (j16 <= 600 || j16 > 1000) ? 7 : 6 : 5 : 4 : 3 : 2;
        g0 g0Var = g0.INSTANCE;
        g0Var.y(1246, i16);
        g0Var.y(1246, 0);
        h7 h7Var = c0Var.f82237b;
        if (h7Var != null) {
            if (x8.K0(c0Var.f82238c)) {
                ICommLibReader iCommLibReaderL2 = h7Var.T1() != null ? h7Var.T1().l2(false) : p7.b();
                if (iCommLibReaderL2 != null) {
                    c0Var.f82238c = iCommLibReaderL2.Z0();
                }
            }
            if (c0Var.f82239d < 0) {
                int iOrdinal = i1.a(h7Var).ordinal();
                if (iOrdinal == 0) {
                    c0Var.f82239d = 2;
                } else if (iOrdinal == 1) {
                    c0Var.f82239d = 4;
                } else if (iOrdinal == 2) {
                    c0Var.f82239d = 3;
                } else if (iOrdinal != 3) {
                    c0Var.f82239d = -1;
                } else {
                    c0Var.f82239d = 5;
                }
            }
            if (c0Var.f82239d == 3) {
                c0Var.f82240e = XWalkEnvironment.d() + "";
            }
        }
        if (h7Var == null || h7Var.T1() == null) {
            strA = "";
        } else {
            String strQ = h7Var.T1().Q();
            boolean z16 = x8.f182599a;
            strA = r0.a(strQ != null ? strQ : "");
        }
        com.tencent.mm.plugin.appbrand.report.d.f82743a.b(18794, String.format("%d,%s,%s,%s,%d,%s", Long.valueOf(j16), str, strA, c0Var.f82238c, Integer.valueOf(c0Var.f82239d), c0Var.f82240e));
    }
}
