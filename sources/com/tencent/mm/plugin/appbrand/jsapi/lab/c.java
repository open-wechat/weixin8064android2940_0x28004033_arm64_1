package com.tencent.mm.plugin.appbrand.jsapi.lab;

import bv4.n0;
import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.x8;
import el4.n;
import fl4.v;

/* loaded from: classes8.dex */
final class c implements j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r rVar) {
        IPCString iPCString = (IPCString) obj;
        v vVar = (v) n0.c(v.class);
        if (iPCString == null || x8.K0(iPCString.f64406d) || vVar == null) {
            rVar.a(null);
            return;
        }
        JsApiGetLabInfo$GetLabInfoResult jsApiGetLabInfo$GetLabInfoResult = new JsApiGetLabInfo$GetLabInfoResult();
        n nVar = (n) vVar;
        jsApiGetLabInfo$GetLabInfoResult.f76591d = nVar.da(iPCString.f64406d);
        jsApiGetLabInfo$GetLabInfoResult.f76592e = nVar.fa(iPCString.f64406d);
        rVar.a(jsApiGetLabInfo$GetLabInfoResult);
    }
}
