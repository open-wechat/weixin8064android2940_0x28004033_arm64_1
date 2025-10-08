package ru0;

import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import bv4.n0;
import c70.r2;
import com.tencent.mm.app.e5;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes11.dex */
public class h implements e5 {
    @Override // com.tencent.mm.app.e5
    public void S0(String str) {
        p.A = SystemClock.uptimeMillis();
    }

    @Override // com.tencent.mm.app.e5
    public void d6(String str) {
        if (p.f349603z > 0 && p.A > 0) {
            long jUptimeMillis = SystemClock.uptimeMillis() - p.A;
            r2 r2Var = (r2) n0.c(r2.class);
            int i16 = p.f349603z;
            ((com.tencent.mm.feature.performance.q) r2Var).getClass();
            List list = yh.p.f436776a;
            if (jUptimeMillis > nh.d.c() && i16 > 0) {
                xg.b bVarB = xg.b.b(jUptimeMillis);
                if (bVarB.f423249m) {
                    long jMax = Math.max(1L, jUptimeMillis / 60000);
                    int iC = bVarB.c();
                    int iD = bVarB.d();
                    long j16 = i16 / jMax;
                    if (j16 > 2) {
                        String strG = yh.i.g();
                        String str2 = bVarB.f423245i;
                        String strC = yh.j.c(null, true);
                        if (!TextUtils.isEmpty(bVarB.f423247k) && ("background".equals(bVarB.f423245i) || "bg".equals(bVarB.f423245i))) {
                            str2 = "bg-" + bVarB.f423247k;
                        }
                        String str3 = str2;
                        m2.j("Matrix.battery.BatteryReporter", "#reportTmsLocationException", null);
                        SparseArray sparseArray = yh.s.f436821a;
                        yh.s.b(1, 5, strG, "", iC, iD, "avgTmsLocationErr", j16, "", 0L, "duringMin", jMax, str3, null, bVarB.f423238b, bVarB.f423241e, bVarB.f423246j, strC);
                    }
                }
            }
        }
        p.f349603z = 0;
        p.A = -1L;
    }
}
