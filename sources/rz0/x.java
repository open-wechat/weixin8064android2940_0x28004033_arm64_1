package rz0;

import com.tencent.mm.autogen.events.FMessageMobileFilterEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.l9;
import dl.m9;

/* loaded from: classes7.dex */
public class x extends com.tencent.mm.sdk.event.n {
    public x() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        FMessageMobileFilterEvent fMessageMobileFilterEvent = (FMessageMobileFilterEvent) iEvent;
        if (fMessageMobileFilterEvent instanceof FMessageMobileFilterEvent) {
            fMessageMobileFilterEvent.f51576h.f213581a = true;
            l9 l9Var = fMessageMobileFilterEvent.f51575g;
            boolean zK0 = x8.K0(p0.e(l9Var.f213490a));
            m9 m9Var = fMessageMobileFilterEvent.f51576h;
            if (zK0 && x8.K0(p0.e(l9Var.f213491b))) {
                m2.j("MicroMsg.FMessageMobileFilterListenerImpl", "mobile fmessage not found by phonemd5 or fullphonemd5", null);
            } else {
                m9Var.f213581a = false;
            }
        }
        return false;
    }
}
