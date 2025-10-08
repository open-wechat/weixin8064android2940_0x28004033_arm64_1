package com.tencent.mm.plugin.appbrand.jsapi.advertise;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.plugin.appbrand.config.AppBrandInitConfigWC;
import com.tencent.mm.plugin.appbrand.jsapi.l;
import com.tencent.mm.plugin.appbrand.k6;
import com.tencent.mm.plugin.appbrand.luggage.export.functionalpage.x;
import com.tencent.mm.plugin.appbrand.service.c0;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.x8;
import kotlin.jvm.internal.o;
import q51.f2;

/* loaded from: classes.dex */
public final class h extends e {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.advertise.e
    public void C(int i16) {
        g0.INSTANCE.y(f2.CTRL_INDEX, i16);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.advertise.e
    public void D(l lVar) {
        AppBrandInitConfigWC appBrandInitConfigWCA0;
        c0 service = (c0) lVar;
        o.g(service, "service");
        k6 k6VarI0 = service.I0();
        if (k6VarI0 == null || (appBrandInitConfigWCA0 = k6VarI0.a0()) == null) {
            return;
        }
        int i16 = appBrandInitConfigWCA0.f28816z + 1000;
        String appId = service.getAppId();
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[2];
        objArr[0] = Integer.valueOf(i16);
        boolean z16 = x8.f182599a;
        if (appId == null) {
            appId = "";
        }
        objArr[1] = appId;
        g0Var.c(15651, objArr);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.advertise.e
    public void E(l lVar, Intent intent, int i16) {
        c0 service = (c0) lVar;
        o.g(service, "service");
        o.g(intent, "intent");
        k6 k6VarI0 = service.I0();
        Activity activityU = k6VarI0 != null ? k6VarI0.U() : null;
        if (activityU == null) {
            service.a(i16, o("fail:internal error invalid android context"));
        } else if (service instanceof x) {
            intent.setClassName(activityU, "com.tencent.mm.plugin.sns.ui.SnsAdNativeLandingPagesPreviewUI");
            ue.h.a(activityU).j(intent, new g(service, i16, this));
        } else {
            oq4.l.j(activityU, "sns", ".ui.SnsAdNativeLandingPagesPreviewUI", intent, null);
            service.a(i16, o("ok"));
        }
    }
}
