package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import uw0.c0;
import wd1.b2;
import wd1.c2;

/* loaded from: classes13.dex */
public final class l implements c2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GetSubscribeMsgListExecutor f77488a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ c0 f77489b;

    public l(GetSubscribeMsgListExecutor getSubscribeMsgListExecutor, c0 c0Var) {
        this.f77488a = getSubscribeMsgListExecutor;
        this.f77489b = c0Var;
    }

    @Override // wd1.c2
    public void a(b2 b2Var) {
        e eVar = this.f77488a.f77442i;
        if (eVar != null) {
            ((q) eVar).b(this.f77489b);
        }
    }
}
