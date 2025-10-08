package wr;

import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.SendMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.mt;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class j5 extends com.tencent.mm.sdk.event.n {
    public j5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        SendMsgEvent sendMsgEvent = (SendMsgEvent) iEvent;
        n7 n7Var = n7.f50963f;
        Iterator it = x8.P1(sendMsgEvent.f52094g.f213611a.split(",")).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            boolean zA = dv0.v1.a(str);
            mt mtVar = sendMsgEvent.f52094g;
            if (zA) {
                dv0.t1 t1VarA = dv0.u1.a(str);
                t1VarA.e(mtVar.f213612b);
                t1VarA.i(mtVar.f213613c);
                t1VarA.f216435f = mtVar.f213614d;
                t1VarA.b();
            } else {
                dv0.t1 t1VarA2 = dv0.u1.a(str);
                t1VarA2.h(str);
                t1VarA2.e(mtVar.f213612b);
                t1VarA2.i(mtVar.f213613c);
                t1VarA2.f216435f = mtVar.f213614d;
                t1VarA2.f216438i = 4;
                t1VarA2.a().a();
            }
        }
        return false;
    }
}
