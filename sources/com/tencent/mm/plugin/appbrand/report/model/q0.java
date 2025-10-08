package com.tencent.mm.plugin.appbrand.report.model;

import com.tencent.mm.plugin.appbrand.report.l2;
import com.tencent.mm.plugin.report.service.KVCommCrossProcessReceiver;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class q0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Object[] f82976d;

    public q0(r0 r0Var, Object[] objArr) {
        this.f82976d = objArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = this.f82976d;
        com.tencent.mm.plugin.appbrand.profile.c cVar = (com.tencent.mm.plugin.appbrand.profile.c) uc.f.d(com.tencent.mm.plugin.appbrand.profile.c.class, true);
        if (cVar == null) {
            m2.e("MicroMsg.AppBrand.Report.kv_14992", "report get null kvReporter", null);
            return;
        }
        try {
            String str = (String) objArr[18];
            if (!x8.K0(str)) {
                int iIndexOf = str.indexOf(63);
                objArr[18] = iIndexOf < 0 ? "" : eo.r0.a(str.substring(iIndexOf + 1, str.length()));
            }
        } catch (Exception unused) {
            objArr[18] = "";
        }
        ((q91.d) cVar).c(14992, l2.a(objArr));
        if (a3.q()) {
            return;
        }
        KVCommCrossProcessReceiver.d();
        com.tencent.mm.plugin.appbrand.report.d.f(false);
    }
}
