package com.tencent.mm.plugin.appbrand.jsapi.msgsubscription;

import uw0.a0;
import uw0.p1;

/* loaded from: classes13.dex */
public final class m implements a0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ GetSubscribeMsgListExecutor f77490a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ p1 f77491b;

    public m(GetSubscribeMsgListExecutor getSubscribeMsgListExecutor, p1 p1Var) {
        this.f77490a = getSubscribeMsgListExecutor;
        this.f77491b = p1Var;
    }

    @Override // uw0.a0
    public void onDismiss() {
        e eVar = this.f77490a.f77442i;
        if (eVar != null) {
            ((q) eVar).b(this.f77491b);
        }
    }
}
