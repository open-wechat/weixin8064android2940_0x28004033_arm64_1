package i14;

import com.tencent.mm.autogen.events.GetIsEnrolledEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import dl.bg;

/* loaded from: classes.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        GetIsEnrolledEvent getIsEnrolledEvent = (GetIsEnrolledEvent) iEvent;
        int i16 = getIsEnrolledEvent.f51745g.f212314a;
        m2.j("MicroMsg.GetIsEnrolledListener", "hy: check mode: %d", Integer.valueOf(i16));
        bg bgVar = getIsEnrolledEvent.f51746h;
        if (i16 != 1 || !g0.c()) {
            m2.s("MicroMsg.GetIsEnrolledListener", "hy: not support", null);
            bgVar.f212419a = -1;
            return false;
        }
        boolean zP = dd5.a.p(a3.f181960a);
        m2.j("MicroMsg.GetIsEnrolledListener", "hy: has enrolled fingerprint: %b", Boolean.valueOf(zP));
        bgVar.f212419a = zP ? 1 : 0;
        return false;
    }
}
