package m84;

import b94.c0;
import b94.d0;
import b94.e2;
import b94.k2;
import b94.n1;
import b94.p1;
import com.tencent.mm.autogen.events.TingChatRoomStateActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import dl.wy;

/* loaded from: classes9.dex */
public final class e extends com.tencent.mm.sdk.event.n {
    public e() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        e2 e2VarO0;
        c0 c0VarT1;
        TingChatRoomStateActionEvent event = (TingChatRoomStateActionEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        v vVar = v.f303586a;
        n1 n1VarA = vVar.a();
        boolean z16 = ((n1VarA == null || (e2VarO0 = ((p1) n1VarA).o0()) == null || (c0VarT1 = ((k2) e2VarO0).t1()) == null) ? null : ((d0) c0VarT1).g0()) != null;
        wy wyVar = event.f52233g;
        wyVar.f214510a = z16;
        if (vVar.c(n1VarA) && z16) {
            wyVar.f214511b = true;
        }
        return true;
    }
}
