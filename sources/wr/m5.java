package wr;

import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.SetLocalQQMobileEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.au;

/* loaded from: classes7.dex */
public class m5 extends com.tencent.mm.sdk.event.n {
    public m5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        n7 n7Var = n7.f50963f;
        au auVar = ((SetLocalQQMobileEvent) iEvent).f52108g;
        com.tencent.mm.ui.contact.f1.c(auVar.f212339a, auVar.f212340b);
        return false;
    }
}
