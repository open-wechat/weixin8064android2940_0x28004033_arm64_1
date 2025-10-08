package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;

@cv4.b(dependencies = {h9.class})
/* loaded from: classes7.dex */
public final class r extends bv4.w implements j11.k0 {
    public j11.j0 aa(String imgPath) {
        boolean zB;
        kotlin.jvm.internal.o.g(imgPath, "imgPath");
        p pVar = q.f83405e;
        q qVarA = pVar.a();
        if (qVarA == null) {
            m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "queryNonExpired, storage is null", null);
            return null;
        }
        AppBrandScreenshotInfo appBrandScreenshotInfoX0 = qVarA.x0(imgPath);
        if (appBrandScreenshotInfoX0 == null) {
            m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "queryNonExpired, screenshotPath: " + imgPath + ", screenshotInfo is null", null);
            return null;
        }
        m2.j("MicroMsg.AppBrandScreenshotInfoStorage", "queryNonExpired, screenshotInfo: " + appBrandScreenshotInfoX0, null);
        q qVarA2 = pVar.a();
        if (qVarA2 == null) {
            m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "deleteAllExpired, storage is null", null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).p(new o(qVarA2));
        }
        String str = appBrandScreenshotInfoX0.field_screenshotPath;
        if ((str == null || appBrandScreenshotInfoX0.field_screenshotMd5 == null || appBrandScreenshotInfoX0.field_appId == null || appBrandScreenshotInfoX0.field_nickname == null || appBrandScreenshotInfoX0.field_iconUrl == null) ? false : true) {
            String str2 = appBrandScreenshotInfoX0.field_screenshotMd5;
            kotlin.jvm.internal.o.d(str);
            zB = kotlin.jvm.internal.o.b(str2, w6.q(str));
        } else {
            zB = false;
        }
        if (!zB) {
            m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "queryNonExpired, screenshotInfo is invalid", null);
            if (qVarA.delete(appBrandScreenshotInfoX0, new String[0])) {
                return null;
            }
            m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "queryNonExpired, delete screenshotInfo fail", null);
            return null;
        }
        String str3 = appBrandScreenshotInfoX0.field_screenshotPath;
        kotlin.jvm.internal.o.d(str3);
        r6 r6Var = new r6(z7.a(str3));
        if ((r6Var.m() && r6Var.y() == appBrandScreenshotInfoX0.field_screenshotLastModified) ? false : true) {
            m2.s("MicroMsg.AppBrandScreenshotInfoStorage", "queryNonExpired, screenshotInfo has modified", null);
            return null;
        }
        if (!(fp.d.a() - appBrandScreenshotInfoX0.field_screenshotLastModified >= 2592000000L)) {
            return appBrandScreenshotInfoX0;
        }
        m2.s("MicroMsg.AppBrandScreenshotInfoStorage", "queryNonExpired, screenshotInfo is expired", null);
        return null;
    }
}
