package kz2;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import nt0.n8;

/* loaded from: classes.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (System.currentTimeMillis() - ((Long) n8.b().q().l(209408, 0L)).longValue() > 86400000) {
            m2.j("MicroMsg.Label.PostTaskGetContactLabelListener", "cpan[callback] get contact label list.", null);
            n8.e().g(new nz2.d());
            n8.b().q().w(209408, Long.valueOf((System.currentTimeMillis() - 86400000) + 1800000));
        }
        return false;
    }
}
