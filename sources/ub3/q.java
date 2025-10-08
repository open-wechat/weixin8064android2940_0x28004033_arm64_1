package ub3;

import com.tencent.mm.autogen.events.LbsroomLogicEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ri;
import rg0.j1;

/* loaded from: classes9.dex */
public class q extends com.tencent.mm.sdk.event.n {
    public q() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        LbsroomLogicEvent lbsroomLogicEvent = (LbsroomLogicEvent) iEvent;
        int i16 = lbsroomLogicEvent.f51813g.f213917a;
        ri riVar = lbsroomLogicEvent.f51814h;
        switch (i16) {
            case 1:
                sb3.e.c(null, 0);
                return false;
            case 2:
                sb3.e.a(0);
                return false;
            case 3:
                riVar.f213995a = x8.q1((Integer) j1.u().d().l(143875, 0)) == 1;
                return false;
            case 4:
                j1.u().d().w(143875, 1);
                return false;
            case 5:
                j1.u().d().w(143875, 0);
                return false;
            case 6:
                sb3.e.b(null);
                return false;
            case 7:
                Long l16 = (Long) j1.u().d().l(8210, null);
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (l16 != null && jCurrentTimeMillis <= l16.longValue()) {
                    z = false;
                }
                riVar.f213995a = z;
                return false;
            default:
                m2.e("OnLbsroomLogicListener", "LbsroomLogicEvent unkown opcode!", null);
                return false;
        }
    }
}
