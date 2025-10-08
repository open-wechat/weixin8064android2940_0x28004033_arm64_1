package com.tencent.mm.plugin.appbrand.jsapi.lab;

import bv4.n0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.sdk.platformtools.x8;
import el4.n;
import fl4.v;

/* loaded from: classes8.dex */
final class f implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        JsApiSetLabInfo$IPCSetLabInfoRequest jsApiSetLabInfo$IPCSetLabInfoRequest = (JsApiSetLabInfo$IPCSetLabInfoRequest) obj;
        v vVar = (v) n0.c(v.class);
        if (jsApiSetLabInfo$IPCSetLabInfoRequest != null) {
            String str = jsApiSetLabInfo$IPCSetLabInfoRequest.f76593d;
            if (!x8.K0(str) && vVar != null) {
                n nVar = (n) vVar;
                if (!nVar.da(str)) {
                    rVar.a(new IPCBoolean(false));
                    return;
                } else {
                    nVar.ma(str, jsApiSetLabInfo$IPCSetLabInfoRequest.f76594e);
                    rVar.a(new IPCBoolean(true));
                    return;
                }
            }
        }
        rVar.a(null);
    }
}
