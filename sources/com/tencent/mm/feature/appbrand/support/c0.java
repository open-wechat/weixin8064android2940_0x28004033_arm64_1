package com.tencent.mm.feature.appbrand.support;

import android.text.TextUtils;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.appusage.AppBrandCommonUsedTransferData;
import com.tencent.mm.plugin.appbrand.config.AppBrandGlobalSystemConfig;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import wq4.vy6;
import wq4.w20;

@cv4.b
/* loaded from: classes8.dex */
public final class c0 extends bv4.w implements yr.j {
    public void aa(int i16) {
        String str;
        m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "fetchCommonUsedAppFromServer scene:%d", Integer.valueOf(i16));
        if (!com.tencent.mm.plugin.appbrand.appusage.j0.f()) {
            m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "don't support fetch CommonUsedWeApp", null);
            return;
        }
        if (com.tencent.mm.plugin.appbrand.appusage.j0.f72075n == 0) {
            com.tencent.mm.plugin.appbrand.appusage.j0.f72075n = ((Long) rg0.j1.u().d().m(y2.USERINFO_APP_BRAND_COMMON_USE_LAST_REQUEST_TIME_LONG, 0L)).longValue();
        }
        long jOptLong = 1200;
        if (com.tencent.mm.plugin.appbrand.appusage.j0.f72076o == 0) {
            com.tencent.mm.plugin.appbrand.appusage.j0.f72076o = ((Long) rg0.j1.u().d().m(y2.USERINFO_APP_BRAND_COMMON_USE_NEXT_REQ_INTERVAL_LONG, 1200L)).longValue();
        }
        long j16 = com.tencent.mm.plugin.appbrand.appusage.j0.f72076o;
        String str2 = AppBrandGlobalSystemConfig.b().f72794q1;
        m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "getDefaultNextRequestInterval wxaCommUseSetting:%s", str2);
        boolean z16 = false;
        if (!TextUtils.isEmpty(str2)) {
            try {
                jOptLong = new lf0.g(str2).optLong("UpdateRegularlyReqFreqSeconds", 1200L);
            } catch (Exception e16) {
                m2.n("MicroMsg.AppBrandCommonUsedAppLogic", e16, "", new Object[0]);
            }
        }
        com.tencent.mm.plugin.appbrand.appusage.j0.f72076o = Math.max(j16, jOptLong);
        int count = ((com.tencent.mm.plugin.appbrand.appusage.l0) h9.Ma(com.tencent.mm.plugin.appbrand.appusage.l0.class)).getCount();
        boolean z17 = x8.i1() - com.tencent.mm.plugin.appbrand.appusage.j0.f72075n >= com.tencent.mm.plugin.appbrand.appusage.j0.f72076o;
        m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "checkNeedUpdate, needUpdate:%b, count:%d\uff0c nextRequestInterval:%d", Boolean.valueOf(z17), Integer.valueOf(count), Long.valueOf(com.tencent.mm.plugin.appbrand.appusage.j0.f72076o));
        if (z17 && count > 0) {
            z16 = true;
        }
        if (!z16) {
            m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "don't need to do fetch CommonUsedWeApp", null);
            return;
        }
        if (com.tencent.mm.plugin.appbrand.appusage.j0.f72068g) {
            m2.j("MicroMsg.AppBrandCommonUsedAppLogic", "is fetching data from server", null);
            return;
        }
        com.tencent.mm.plugin.appbrand.appusage.j0.f72068g = true;
        if (TextUtils.isEmpty(com.tencent.mm.plugin.appbrand.appusage.j0.f72065d)) {
            w20 w20VarB = com.tencent.mm.plugin.appbrand.appusage.j0.b();
            String str3 = w20VarB != null ? w20VarB.f413089i : "";
            com.tencent.mm.plugin.appbrand.appusage.j0.f72065d = str3;
            str = str3;
        } else {
            str = com.tencent.mm.plugin.appbrand.appusage.j0.f72065d;
        }
        new com.tencent.mm.plugin.appbrand.appusage.i0(i16, str).j();
    }

    public AppBrandCommonUsedTransferData da() {
        String str;
        AppBrandCommonUsedTransferData appBrandCommonUsedTransferData = com.tencent.mm.plugin.appbrand.appusage.j0.f72074m;
        if (TextUtils.isEmpty(com.tencent.mm.plugin.appbrand.appusage.j0.f72066e)) {
            w20 w20VarB = com.tencent.mm.plugin.appbrand.appusage.j0.b();
            str = w20VarB != null ? w20VarB.f413094q : "";
            com.tencent.mm.plugin.appbrand.appusage.j0.f72066e = str;
        } else {
            str = com.tencent.mm.plugin.appbrand.appusage.j0.f72066e;
        }
        appBrandCommonUsedTransferData.f71936f = str;
        appBrandCommonUsedTransferData.f71935e = com.tencent.mm.plugin.appbrand.appusage.j0.d();
        appBrandCommonUsedTransferData.f71934d = com.tencent.mm.plugin.appbrand.appusage.j0.e();
        vy6 vy6Var = com.tencent.mm.plugin.appbrand.appusage.j0.c(a3.f181960a).f401623d;
        appBrandCommonUsedTransferData.f71937g = vy6Var.f412970e;
        appBrandCommonUsedTransferData.f71938h = vy6Var.f412969d;
        return appBrandCommonUsedTransferData;
    }
}
