package x35;

import bv4.n0;
import com.tencent.mm.autogen.events.RevokeNativeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dl.es;

/* loaded from: classes7.dex */
public final class z extends com.tencent.mm.sdk.event.n {
    public z() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeNativeMsgEvent event = (RevokeNativeMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        es esVar = event.f52061g;
        i8 i8VarN = sn0.g0.U0.n(esVar.f212743c, esVar.f212741a);
        long jP0 = i8VarN != null ? i8VarN.P0() : 0L;
        m2.j("MicroMsg.TopMsgRevokeNativeMessageListener", "revokeNativeMsg callback srvId:%s", Long.valueOf(jP0));
        if (i8VarN == null || jP0 == 0) {
            return false;
        }
        u uVarFa = ((f0) n0.c(f0.class)).fa(i8VarN.V0());
        if (uVarFa != null) {
            uVarFa.a(jP0);
        }
        w35.a.f388867a.a(6, jP0);
        return false;
    }
}
