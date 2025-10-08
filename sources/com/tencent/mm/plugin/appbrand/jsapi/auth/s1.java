package com.tencent.mm.plugin.appbrand.jsapi.auth;

import com.tencent.mm.plugin.appbrand.jsapi.auth.entity.MMAuthScopeRiskInfo;
import java.util.List;
import kotlin.coroutines.Continuation;
import wq4.xi5;
import wq4.yi5;

/* loaded from: classes8.dex */
public final class s1 extends o1 {
    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.o1
    public Object K(com.tencent.mm.plugin.appbrand.y yVar, List list, Continuation continuation) {
        if (list.contains("scope.voip")) {
            zs4.b.g(new p1(yVar));
        }
        return oh5.f0.f319900a;
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.auth.o1
    public Object L(com.tencent.mm.plugin.appbrand.y yVar, xi5 xi5Var, Continuation continuation) {
        yi5 risk_popup_info = xi5Var.f414366e;
        kotlin.jvm.internal.o.f(risk_popup_info, "risk_popup_info");
        MMAuthScopeRiskInfo mMAuthScopeRiskInfo = new MMAuthScopeRiskInfo(risk_popup_info);
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        zs4.b.g(new r1(this, yVar, mMAuthScopeRiskInfo, rVar));
        Object objI = rVar.i();
        return objI == uh5.a.f373049d ? objI : oh5.f0.f319900a;
    }
}
