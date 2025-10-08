package com.tencent.mm.plugin.appbrand.screenshot;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public final class p {
    public p(kotlin.jvm.internal.i iVar) {
    }

    public final q a() {
        return (q) h9.Ma(q.class);
    }

    public final boolean b(AppBrandScreenshotInfo screenshotInfo) {
        kotlin.jvm.internal.o.g(screenshotInfo, "screenshotInfo");
        q qVarA = a();
        if (qVarA == null) {
            m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "insert, storage is null", null);
            return false;
        }
        boolean zInsert = qVarA.insert(screenshotInfo);
        q qVarA2 = q.f83405e.a();
        if (qVarA2 == null) {
            m2.e("MicroMsg.AppBrandScreenshotInfoStorage", "deleteAllExpired, storage is null", null);
        } else {
            ((rd5.t0) rd5.t0.f344539d).p(new o(qVarA2));
        }
        return zInsert;
    }
}
