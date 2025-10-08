package mc3;

import com.tencent.mm.autogen.events.NotifyPushNewTipsEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.component.fc;
import dl.xl;
import jc3.l;
import jc3.m;

/* loaded from: classes7.dex */
public class e extends n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        NotifyPushNewTipsEvent notifyPushNewTipsEvent = (NotifyPushNewTipsEvent) iEvent;
        if (notifyPushNewTipsEvent == null) {
            return true;
        }
        xl xlVar = notifyPushNewTipsEvent.f51898g;
        if (x8.K0(xlVar.f214584a)) {
            return true;
        }
        m2.j("NotifyPushNewTipsEventIListener", "NotifyPushNewTipsEvent %s", xlVar.f214584a);
        l lVar = (l) m.f279135a.get(xlVar.f214584a);
        if (lVar == null) {
            return true;
        }
        m2.j("MicroMsg.ChattingUI.HeaderComponent", "onCallback", null);
        ((fc) lVar).f187378a.A0();
        return true;
    }
}
