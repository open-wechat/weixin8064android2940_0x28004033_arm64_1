package hz1;

import com.tencent.mm.autogen.events.ExtCallEvent;
import com.tencent.mm.plugin.extqlauncher.provider.ExtControlProviderQLauncher;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.a8;

/* loaded from: classes9.dex */
public class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        ExtCallEvent extCallEvent = (ExtCallEvent) iEvent;
        if (!(extCallEvent instanceof ExtCallEvent)) {
            m2.f("MicroMsg.ExtCallEventListener", "mismatched event", null);
            return false;
        }
        a8 a8Var = extCallEvent.f51538g;
        ExtControlProviderQLauncher extControlProviderQLauncher = new ExtControlProviderQLauncher(a8Var.f212288c, a8Var.f212286a, a8Var.f212287b);
        a8 a8Var2 = extCallEvent.f51538g;
        extCallEvent.f51539h.f212387a = extControlProviderQLauncher.query(a8Var2.f212289d, null, null, a8Var2.f212290e, null);
        return true;
    }
}
