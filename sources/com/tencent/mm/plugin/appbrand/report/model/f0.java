package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.report.l2;
import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Arrays;

/* loaded from: classes8.dex */
public class f0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object[] f82849d;

    public f0(g0 g0Var, Object[] objArr) {
        this.f82849d = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = this.f82849d;
        com.tencent.mm.plugin.appbrand.profile.c cVar = (com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true);
        if (cVar == null) {
            m2.e("MicroMsg.AppBrand.Report.kv_13536", "report get null kvReporter", null);
            return;
        }
        try {
            try {
                String str = (String) objArr[19];
                if (!x8.K0(str)) {
                    objArr[19] = o21.a.a(str);
                }
                String str2 = (String) objArr[19];
                if ((str2 == null ? "" : str2).length() > 1024) {
                    objArr[19] = str2.substring(0, 1024);
                }
            } catch (Exception unused) {
                objArr[19] = "";
                boolean z16 = x8.f182599a;
            }
            int[] iArr = {1, 11, 13};
            for (int i16 = 0; i16 < 3; i16++) {
                int i17 = iArr[i16];
                String str3 = (String) objArr[i17];
                boolean z17 = x8.f182599a;
                if ((str3 == null ? "" : str3).length() > 1024) {
                    objArr[i17] = str3.substring(0, 1024);
                }
            }
            m2.j("MicroMsg.AppBrand.Report.kv_13536", "report " + Arrays.deepToString(objArr), null);
            ((q91.d) cVar).c(13536, l2.a(objArr));
            if (a3.q()) {
                return;
            }
            KVCommCrossProcessReceiver.d();
            com.tencent.mm.plugin.appbrand.report.d.f(false);
        } catch (Throwable th6) {
            String str4 = (String) objArr[19];
            boolean z18 = x8.f182599a;
            if ((str4 != null ? str4 : "").length() > 1024) {
                objArr[19] = str4.substring(0, 1024);
            }
            throw th6;
        }
    }
}
