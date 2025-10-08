package mv0;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.ub;
import rg0.j1;

/* loaded from: classes.dex */
public class k0 extends com.tencent.mm.sdk.event.n {
    public k0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (x8.H1(x8.k1((Long) j1.u().d().l(66818, null), 0L)) * 1000 > 1800000) {
            int iJ1 = x8.j1((Integer) j1.u().d().l(66820, null), -99999);
            if (iJ1 != -99999) {
                ub.b(9, iJ1 + "");
                j1.u().d().w(66820, -99999);
            }
            j1.u().d().w(66818, Long.valueOf(x8.i1()));
        }
        return false;
    }
}
