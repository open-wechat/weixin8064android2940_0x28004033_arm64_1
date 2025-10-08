package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes4.dex */
class k0 implements com.tencent.mm.ipcinvoker.j {
    private k0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        OpenBusinessViewUtil$BusinessAppInfoParcel openBusinessViewUtil$BusinessAppInfoParcel = (OpenBusinessViewUtil$BusinessAppInfoParcel) obj;
        boolean zG0 = ((x) h9.Ma(x.class)).G0(openBusinessViewUtil$BusinessAppInfoParcel.f76115d, openBusinessViewUtil$BusinessAppInfoParcel.f76118g, openBusinessViewUtil$BusinessAppInfoParcel.f76116e, openBusinessViewUtil$BusinessAppInfoParcel.f76117f);
        m2.j("MicroMsg.OpenBusinessViewUtil", "setBusinessAppInfoTask ret:%b", Boolean.valueOf(zG0));
        rVar.a(new IPCBoolean(zG0));
    }
}
