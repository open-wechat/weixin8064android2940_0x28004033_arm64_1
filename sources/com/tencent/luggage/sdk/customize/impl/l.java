package com.tencent.luggage.sdk.customize.impl;

import bv4.w;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import l41.u;

@cv4.b
/* loaded from: classes.dex */
public final class l extends w implements u {
    @Override // l41.u
    public int G8() {
        nh5.a.g(null, ze0.c.a(i.f28852a.getClass()));
        IPCInteger iPCInteger = (IPCInteger) com.tencent.mm.ipcinvoker.extension.l.b(a3.f181961b, null, i.class);
        int i16 = iPCInteger != null ? iPCInteger.f64404d : -1;
        m2.j("MicroMsg.AppBrand.LuggageBLEScanStats", "recordScanStart#Agent, id: " + i16, null);
        return i16;
    }

    @Override // l41.u
    public void v8(int i16) {
        IPCInteger iPCInteger = new IPCInteger(i16);
        j jVar = j.f28853d;
        k kVar = k.f28854d;
        nh5.a.g(null, ze0.c.a(jVar.getClass()));
        com.tencent.mm.ipcinvoker.extension.l.a(a3.f181961b, iPCInteger, jVar.getClass(), kVar);
    }

    @Override // l41.u
    public boolean wh() {
        nh5.a.g(null, ze0.c.a(h.f28851a.getClass()));
        IPCBoolean iPCBoolean = (IPCBoolean) com.tencent.mm.ipcinvoker.extension.l.b(a3.f181961b, null, h.class);
        boolean z16 = iPCBoolean != null ? iPCBoolean.f64400d : false;
        m2.j("MicroMsg.AppBrand.LuggageBLEScanStats", "isScanningTooFrequently#Agent, isTooFrequently: " + z16, null);
        return z16;
    }
}
