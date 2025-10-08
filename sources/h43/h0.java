package h43;

import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import nt0.n8;
import rg0.j1;

/* loaded from: classes.dex */
public class h0 extends com.tencent.mm.sdk.event.n {
    public h0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws Throwable {
        if (j1.a()) {
            k0.fa().getClass();
            if (System.currentTimeMillis() - x8.k1((Long) n8.b().q().l(102409, null), 0L) > 900000) {
                k0.fa().a();
                a0 a0VarFa = k0.fa();
                long jCurrentTimeMillis = System.currentTimeMillis();
                a0VarFa.getClass();
                n8.b().q().w(102409, Long.valueOf(jCurrentTimeMillis));
            }
        } else {
            m2.e("MicroMsg.PostTaskMassSendListener", "has not set uin", null);
        }
        return false;
    }
}
