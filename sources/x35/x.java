package x35;

import bv4.n0;
import com.tencent.mm.autogen.events.RevokeMsgEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import dl.ds;

/* loaded from: classes7.dex */
public final class x extends com.tencent.mm.sdk.event.n {
    public x() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        RevokeMsgEvent event = (RevokeMsgEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        ds dsVar = event.f52060g;
        i8 i8Var = dsVar.f212651c;
        long j16 = dsVar.f212653e;
        Object[] objArr = new Object[2];
        objArr[0] = Boolean.valueOf(i8Var != null);
        objArr[1] = Long.valueOf(j16);
        m2.j("MicroMsg.TopMsgRevokeMsgListener", "revokeMsg callback msgInfoNotNull:%s srvId:%s", objArr);
        if (i8Var != null && j16 != 0) {
            u uVarFa = ((f0) n0.c(f0.class)).fa(i8Var.V0());
            if (uVarFa != null) {
                uVarFa.a(j16);
            }
            w35.a.f388867a.a(6, j16);
        }
        return false;
    }
}
