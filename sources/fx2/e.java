package fx2;

import bv4.n0;
import com.tencent.mm.autogen.events.NotifyGroupSolitatireEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import dl.ol;
import dl.pl;

/* loaded from: classes7.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        hx2.a aVarR0;
        NotifyGroupSolitatireEvent notifyGroupSolitatireEvent = (NotifyGroupSolitatireEvent) iEvent;
        if (notifyGroupSolitatireEvent != null) {
            ol olVar = notifyGroupSolitatireEvent.f51889g;
            if (!x8.K0(olVar.f213772b) && !x8.K0(olVar.f213773c)) {
                Integer numValueOf = Integer.valueOf(olVar.f213771a);
                String str = olVar.f213772b;
                String str2 = olVar.f213773c;
                pl plVar = notifyGroupSolitatireEvent.f51890h;
                m2.j("NotifyGroupSolitatireInsertEventIListener", "NotifyGroupSolitatireEvent %s %s %s %s %s", numValueOf, str, str2, Long.valueOf(plVar.f213856b), Long.valueOf(plVar.f213855a));
                int i16 = olVar.f213771a;
                if (i16 == 0 && plVar.f213855a != 0) {
                    hx2.a aVarR02 = ((cx2.e) n0.c(cx2.e.class)).fa().R0(olVar.f213772b, olVar.f213773c, true);
                    if (aVarR02 != null && aVarR02.field_firstMsgId == 0) {
                        aVarR02.field_firstMsgId = plVar.f213855a;
                        m2.j("NotifyGroupSolitatireInsertEventIListener", "NotifyGroupSolitatireEvent username:%s key:%s msgId:%s ret:%s", olVar.f213772b, olVar.f213773c, Long.valueOf(plVar.f213855a), Boolean.valueOf(((cx2.e) n0.c(cx2.e.class)).fa().e1(aVarR02, true)));
                    }
                } else if (i16 == 1 && plVar.f213856b != 0 && (aVarR0 = ((cx2.e) n0.c(cx2.e.class)).fa().R0(olVar.f213772b, olVar.f213773c, true)) != null && aVarR0.field_msgSvrId == 0) {
                    aVarR0.field_msgSvrId = plVar.f213856b;
                    m2.j("NotifyGroupSolitatireInsertEventIListener", "NotifyGroupSolitatireEvent username:%s key:%s msgSvrId:%s ret:%s", olVar.f213772b, olVar.f213773c, Long.valueOf(plVar.f213856b), Boolean.valueOf(((cx2.e) n0.c(cx2.e.class)).fa().e1(aVarR0, true)));
                }
            }
        }
        return true;
    }
}
