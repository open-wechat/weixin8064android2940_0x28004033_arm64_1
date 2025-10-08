package wr;

import com.tencent.mm.app.n7;
import com.tencent.mm.autogen.events.ShowPhoneMenuEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.qu;

/* loaded from: classes.dex */
public class p5 extends com.tencent.mm.sdk.event.n {
    public p5() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) throws NoSuchMethodException, SecurityException {
        n7 n7Var = n7.f50963f;
        qu quVar = ((ShowPhoneMenuEvent) iEvent).f52124g;
        com.tencent.mm.pluginsdk.ui.span.s0.d(quVar.f213950a, quVar.f213951b, quVar.f213952c, quVar.f213953d);
        return true;
    }
}
