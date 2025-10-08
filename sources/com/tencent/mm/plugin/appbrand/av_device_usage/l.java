package com.tencent.mm.plugin.appbrand.av_device_usage;

import com.tencent.mm.plugin.appbrand.backgroundrunning.AppBrandBackgroundRunningApp;
import com.tencent.mm.plugin.appbrand.backgroundrunning.b1;
import com.tencent.mm.plugin.appbrand.backgroundrunning.x0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes8.dex */
public final /* synthetic */ class l extends kotlin.jvm.internal.m implements di5.a {
    public l(Object obj) {
        super(0, obj, o.class, "checkIsAppBrandVOIPInUse", "checkIsAppBrandVOIPInUse()Z", 0);
    }

    @Override // di5.a
    public Object invoke() {
        boolean z16;
        ((o) this.receiver).getClass();
        x0 x0Var = (x0) bv4.n0.c(x0.class);
        if (x0Var != null) {
            Iterator it = ((ArrayList) ((b1) x0Var).fa()).iterator();
            while (it.hasNext()) {
                if (com.tencent.mm.plugin.appbrand.backgroundrunning.w.b(((AppBrandBackgroundRunningApp) it.next()).f72506f, 16)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        } else {
            z16 = false;
        }
        m2.j("MicroMsg.AVDeviceUsageDatas", "checkIsAppBrandVOIPInUse, " + z16, null);
        return Boolean.valueOf(z16);
    }
}
