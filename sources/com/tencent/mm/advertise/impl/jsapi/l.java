package com.tencent.mm.advertise.impl.jsapi;

import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z9;
import l23.a0;
import l23.b0;
import l23.x;
import wk5.n0;

/* loaded from: classes.dex */
public final class l extends b0 {
    @Override // l23.c0
    public String f() {
        return com.tencent.mm.plugin.appbrand.ad.jsapi.c.NAME;
    }

    @Override // l23.b0
    public void s(a0 data) {
        kotlin.jvm.internal.o.g(data, "data");
        String strOptString = data.optString("slotid");
        String instanceName = e().f302069a;
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        String strO0 = n0.o0(instanceName, "-", instanceName);
        if (x8.K0(strOptString)) {
            r().invoke(i(x.f295370d));
        }
        String str = z9.f182649a;
        kotlin.jvm.internal.o.d(strOptString);
        com.tencent.mm.ipcinvoker.extension.l.a(str, new MBJsApiClearAdPushMsg$RequestType(strOptString, strO0), i.class, new k(this));
    }
}
