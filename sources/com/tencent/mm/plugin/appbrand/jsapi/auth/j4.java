package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.oe;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wcdb.core.Database;
import org.json.JSONObject;

/* loaded from: classes8.dex */
public final class j4 extends n0 implements w {

    @Deprecated
    public static final int CTRL_INDEX = 79;

    @Deprecated
    public static final String NAME = "operateWXData";

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.n0
    public void C(oe invokeContext, o oVar) {
        kotlin.jvm.internal.o.g(invokeContext, "invokeContext");
        JSONObject jSONObject = invokeContext.f77596c;
        int iOptInt = jSONObject.optInt("queueLength", -1);
        long jOptLong = jSONObject.optLong("wxdataQueueTimestamp", Database.DictDefaultMatchValue);
        boolean z16 = x8.f182599a;
        o0 o0Var = new o0(iOptInt, jOptLong, System.currentTimeMillis(), false, 0L, 0L, 0L, 0L, 0L, 504, null);
        kotlinx.coroutines.x0 x0VarA = com.tencent.mm.plugin.appbrand.utils.y.a(invokeContext.f77595b);
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(x0VarA, ((yk5.a) kotlinx.coroutines.internal.b0.f293133a).f437514h, null, new d4(this, invokeContext, o0Var, oVar, null), 2, null);
    }
}
