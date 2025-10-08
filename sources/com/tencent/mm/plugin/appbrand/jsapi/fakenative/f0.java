package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

@ve0.a
/* loaded from: classes4.dex */
class f0 implements com.tencent.mm.ipcinvoker.j {
    private f0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCString iPCString = (IPCString) obj;
        w wVarX0 = ((x) h9.Ma(x.class)).x0(iPCString.f64406d);
        OpenBusinessViewUtil$BusinessAppInfoParcel openBusinessViewUtil$BusinessAppInfoParcel = new OpenBusinessViewUtil$BusinessAppInfoParcel();
        if (wVarX0 != null) {
            m2.j("MicroMsg.OpenBusinessViewUtil", "FetchBusinessAppInfoTask cacheKey:%s", wVarX0.field_businessAppInfoKey);
            openBusinessViewUtil$BusinessAppInfoParcel.f76115d = wVarX0.field_businessAppInfoKey;
            openBusinessViewUtil$BusinessAppInfoParcel.f76116e = wVarX0.field_duration;
            openBusinessViewUtil$BusinessAppInfoParcel.f76118g = wVarX0.field_respBuff;
            long j16 = wVarX0.field_lastUpdateTime;
            openBusinessViewUtil$BusinessAppInfoParcel.f76117f = j16;
            if (x8.H1(j16) > openBusinessViewUtil$BusinessAppInfoParcel.f76116e) {
                m2.j("MicroMsg.OpenBusinessViewUtil", "cache is isExpired, should delete it", null);
                ((x) h9.Ma(x.class)).e(iPCString.f64406d);
            }
        }
        rVar.a(openBusinessViewUtil$BusinessAppInfoParcel);
    }
}
