package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import com.tencent.luggage.sdk.jsapi.component.service.x;
import wd1.b2;
import wd1.c0;
import wd1.c2;
import wd1.g2;

/* loaded from: classes13.dex */
public final class p implements c2 {

    /* renamed from: a */
    public final /* synthetic */ JsApiRequestSubscribeMessage$SubscribeMsgTask f77492a;

    /* renamed from: b */
    public final /* synthetic */ c2 f77493b;

    public p(JsApiRequestSubscribeMessage$SubscribeMsgTask jsApiRequestSubscribeMessage$SubscribeMsgTask, c2 c2Var) {
        this.f77492a = jsApiRequestSubscribeMessage$SubscribeMsgTask;
        this.f77493b = c2Var;
    }

    @Override // wd1.c2
    public void a(b2 b2Var) {
        ge.n runtime;
        g2 g2VarS;
        x xVar = this.f77492a.f77448h;
        if (xVar != null && (runtime = xVar.getRuntime()) != null && (g2VarS = runtime.S()) != null) {
            ((c0) g2VarS).a(this);
        }
        this.f77493b.a(b2Var);
    }
}
