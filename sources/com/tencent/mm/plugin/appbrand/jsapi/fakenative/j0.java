package com.tencent.mm.plugin.appbrand.jsapi.fakenative;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.sdk.platformtools.m2;

@ve0.a
/* loaded from: classes4.dex */
class j0 implements com.tencent.mm.ipcinvoker.j {
    private j0() {
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        boolean zE = ((x) h9.Ma(x.class)).e(((IPCString) obj).f64406d);
        m2.j("MicroMsg.OpenBusinessViewUtil", "deleteBusinessAppInfoTask ret:%b", Boolean.valueOf(zE));
        rVar.a(new IPCBoolean(zE));
    }
}
