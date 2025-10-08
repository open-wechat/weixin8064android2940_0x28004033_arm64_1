package lr4;

import android.os.Message;
import bv4.n0;
import com.tencent.mm.autogen.events.WeChatTabRedDotEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.q3;
import dl.f20;

/* loaded from: classes9.dex */
public final class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        WeChatTabRedDotEvent event = (WeChatTabRedDotEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        f20 f20Var = event.f52320g;
        if (f20Var != null) {
            int i16 = f20Var.f212779b ? 3 : !kotlin.jvm.internal.o.b(f20Var.f212781d, "") ? 2 : f20Var.f212780c > 0 ? 1 : 0;
            jr4.g gVar = (jr4.g) n0.c(jr4.g.class);
            boolean z16 = i16 > 0;
            int i17 = f20Var.f212778a;
            String str = f20Var.f212781d;
            int i18 = f20Var.f212780c;
            ((ir4.g) gVar).getClass();
            if (ir4.e.f272221a.n()) {
                ir4.n nVar = ir4.n.f272236a;
                int i19 = i17 != 0 ? i17 != 1 ? i17 != 2 ? i17 != 3 ? -1 : 1012 : 1011 : 1010 : 1009;
                nVar.v().removeMessages(i19);
                q3 q3VarV = nVar.v();
                Message messageObtainMessage = nVar.v().obtainMessage();
                messageObtainMessage.what = i19;
                messageObtainMessage.obj = h65.j.f(Boolean.valueOf(z16), Integer.valueOf(i17), Integer.valueOf(i16), str != null ? str : "", Integer.valueOf(i18));
                q3VarV.sendMessageDelayed(messageObtainMessage, 500L);
            }
        }
        return false;
    }
}
