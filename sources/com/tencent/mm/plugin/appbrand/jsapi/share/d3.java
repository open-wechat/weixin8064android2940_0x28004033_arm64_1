package com.tencent.mm.plugin.appbrand.jsapi.share;

import com.tencent.mm.message.OnAppBrandAppMessageRetransmitEvent;
import com.tencent.mm.sdk.event.IEvent;

/* loaded from: classes7.dex */
public final class d3 extends com.tencent.mm.sdk.event.n {
    public d3() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        rn0.q qVar;
        OnAppBrandAppMessageRetransmitEvent event = (OnAppBrandAppMessageRetransmitEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        if (!rg0.j1.a() || (qVar = event.f64977g) == null) {
            return false;
        }
        String str = qVar.f347446k2;
        if (!(str == null || str.length() == 0)) {
            String appbrandShareActionId = qVar.f347446k2;
            kotlin.jvm.internal.o.f(appbrandShareActionId, "appbrandShareActionId");
            m2 m2Var = new m2();
            if (ph5.z.E(new Integer[]{2, 3}, Integer.valueOf(qVar.f347438i2))) {
                m2Var.f78284a = 1;
                m2Var.f78285b = qVar.f347423f;
                m2Var.f78286c = qVar.f347426f2;
                rn0.a aVar = (rn0.a) qVar.x(rn0.a.class);
                m2Var.f78287d = aVar != null ? aVar.f347184x : null;
            } else {
                m2Var.f78284a = 0;
                m2Var.f78285b = qVar.f347423f;
                m2Var.f78287d = qVar.f347499y;
            }
            n2.b(appbrandShareActionId, m2Var);
        }
        return true;
    }
}
