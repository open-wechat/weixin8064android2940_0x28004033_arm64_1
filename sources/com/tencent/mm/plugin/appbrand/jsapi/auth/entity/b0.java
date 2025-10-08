package com.tencent.mm.plugin.appbrand.jsapi.auth.entity;

import bv4.n0;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import rg0.j1;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/appbrand/jsapi/auth/entity/b0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
final class b0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        m2.j("WxaUserInfoListOperationController", "[DeleteUserTask#invoke]", null);
        if (iPCInteger == null) {
            if (rVar != null) {
                rVar.a(new IPCBoolean(false));
            }
        } else {
            p90.j jVar = (p90.j) n0.c(p90.j.class);
            int i16 = iPCInteger.f64404d;
            ((o90.e) jVar).getClass();
            com.tencent.mm.modelsimple.c0 c0Var = new com.tencent.mm.modelsimple.c0(i16);
            j1.d().a(2700, new a0(c0Var, rVar));
            j1.d().g(c0Var);
        }
    }
}
