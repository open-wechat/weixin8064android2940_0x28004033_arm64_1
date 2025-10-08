package com.tencent.mm.plugin.appbrand.networking;

import com.tencent.mm.plugin.appbrand.t8;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;

/* loaded from: classes8.dex */
public final class g0 implements e0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f81109d;

    public g0(h0 h0Var) {
        this.f81109d = h0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.networking.e0
    public final void g() {
        t8 t8VarG0 = this.f81109d.f81112d.g0();
        HashMap map = new HashMap();
        x61.y yVarE = x61.z.E(a3.f181960a);
        map.put("isConnected", Boolean.valueOf(yVarE != x61.y.None));
        String str = yVarE.f421008d;
        map.put("networkType", str);
        m2.j("MicroMsg.AppBrandOnNetworkStatusChangeEvent", "networkType = %s", str);
        x61.a aVar = new x61.a();
        aVar.u(t8VarG0);
        aVar.t(map);
        aVar.m();
    }
}
