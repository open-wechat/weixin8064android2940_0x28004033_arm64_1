package com.tencent.mm.console;

import android.content.Intent;
import com.tencent.mm.feature.finder.live.k5;
import com.tencent.mm.sdk.platformtools.v9;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import qb2.nc;
import wq4.fe1;

/* loaded from: classes3.dex */
public class j4 implements d5 {
    @Override // com.tencent.mm.console.d5
    public void a(Intent intent) {
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.Shell", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        ((k5) ((s00.z0) bv4.n0.c(s00.z0.class))).getClass();
        if (!vs4.c.a() && !v9.f182560b) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FinderLiveShellService", "Environment denied: not coolassist or monkey env", null);
            return;
        }
        try {
            lf0.g gVar = new lf0.g(intent.getStringExtra("info"));
            fe1 fe1Var = new fe1();
            fe1Var.set(0, Boolean.valueOf(gVar.optBoolean("can_display", false)));
            fe1Var.set(2, Double.valueOf(gVar.optDouble(TPReportKeys.Common.COMMON_NETWORK_SPEED)));
            fe1Var.set(1, Long.valueOf(gVar.optLong("resource_id")));
            ((zd2.l0) nc.f334681a.i(zd2.l0.class)).C3(fe1Var);
        } catch (lf0.f unused) {
        }
    }
}
