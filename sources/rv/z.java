package rv;

import bk1.f0;
import com.tencent.mm.autogen.events.SetRecvTmpMsgOptionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.x8;
import dl.du;
import java.util.LinkedList;
import rg0.j1;

/* loaded from: classes9.dex */
public class z extends com.tencent.mm.sdk.event.n {
    public z() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        du duVar;
        du duVar2;
        LinkedList linkedList;
        SetRecvTmpMsgOptionEvent setRecvTmpMsgOptionEvent = (SetRecvTmpMsgOptionEvent) iEvent;
        if (!(setRecvTmpMsgOptionEvent instanceof SetRecvTmpMsgOptionEvent) || (duVar = setRecvTmpMsgOptionEvent.f52111g) == null || x8.K0(duVar.f212657a) || (linkedList = (duVar2 = setRecvTmpMsgOptionEvent.f52111g).f212658b) == null) {
            return false;
        }
        f0 f0Var = new f0(duVar2.f212657a, linkedList);
        j1.i();
        j1.d().g(f0Var);
        return false;
    }
}
