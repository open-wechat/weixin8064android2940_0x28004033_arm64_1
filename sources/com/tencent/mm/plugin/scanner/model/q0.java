package com.tencent.mm.plugin.scanner.model;

import com.tencent.mm.autogen.events.ProductOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.vo;
import dl.wo;
import go3.e3;

/* loaded from: classes13.dex */
public class q0 extends com.tencent.mm.sdk.event.n {
    public q0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ProductOperationEvent productOperationEvent = (ProductOperationEvent) iEvent;
        vo voVar = productOperationEvent.f51974g;
        if (voVar.f214388a == 0) {
            e3 e3VarB = p0.b(voVar.f214390c, 0);
            vo voVar2 = productOperationEvent.f51974g;
            wo woVar = productOperationEvent.f51975h;
            if (e3VarB == null) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.ProductOperationListener", "error, xml[%s] can not parse", voVar2.f214390c);
                woVar.f214486a = false;
            } else {
                woVar.f214487b = p0.c(voVar2.f214389b, e3VarB);
                woVar.f214488c = com.tencent.mm.plugin.scanner.l1.da().ga(e3VarB.field_thumburl, "@S");
                woVar.f214486a = true;
            }
        }
        return false;
    }
}
