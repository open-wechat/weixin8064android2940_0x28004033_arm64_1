package nf3;

import com.tencent.mm.autogen.events.ProductOperationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.vo;
import dl.wo;

/* loaded from: classes13.dex */
public class e extends com.tencent.mm.sdk.event.n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ProductOperationEvent productOperationEvent = (ProductOperationEvent) iEvent;
        if (productOperationEvent.f51974g.f214388a == 1) {
            j jVarDa = mf3.e.aa().da();
            vo voVar = productOperationEvent.f51974g;
            wo woVar = productOperationEvent.f51975h;
            if (jVarDa == null) {
                m2.s("MicroMsg.MallProductListener", "error, xml[%s] can not parse", voVar.f214390c);
                woVar.f214486a = false;
            } else {
                t tVarC = t.c(null, voVar.f214390c);
                jVarDa.u(tVarC, null);
                woVar.f214487b = jVarDa.p();
                woVar.f214488c = x8.K0(tVarC.a()) ? null : com.tencent.mm.plugin.product.ui.o.m(tVarC.a());
                woVar.f214486a = true;
            }
        }
        return false;
    }
}
