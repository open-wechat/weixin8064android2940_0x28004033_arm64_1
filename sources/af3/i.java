package af3;

import bv4.n0;
import com.tencent.mm.autogen.events.OnChattingUIActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.x8;
import dl.mm;

/* loaded from: classes7.dex */
public class i extends n {
    public i() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        OnChattingUIActionEvent onChattingUIActionEvent = (OnChattingUIActionEvent) iEvent;
        mm mmVar = onChattingUIActionEvent.f51913g;
        if (mmVar.f213595a != 1 || x8.K0(mmVar.f213596b)) {
            return false;
        }
        we3.n nVar = (we3.n) n0.c(we3.n.class);
        nVar.requireAccountInitialized();
        if (nVar.f391487x == null) {
            return false;
        }
        we3.n nVar2 = (we3.n) n0.c(we3.n.class);
        nVar2.requireAccountInitialized();
        df3.b bVar = nVar2.f391487x;
        mm mmVar2 = onChattingUIActionEvent.f51913g;
        String str = mmVar2.f213596b;
        long j16 = mmVar2.f213597c;
        bVar.getClass();
        we3.n nVar3 = (we3.n) n0.c(we3.n.class);
        nVar3.requireAccountInitialized();
        nVar3.f391484u.a(new df3.a(bVar, str, 0, j16));
        return false;
    }
}
