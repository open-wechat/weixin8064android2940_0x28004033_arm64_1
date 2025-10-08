package v94;

import android.os.Message;
import bv4.n0;
import com.tencent.mm.autogen.events.UpdateTopStoryReportSessionIdEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import dl.e00;

/* loaded from: classes9.dex */
public final class a0 extends com.tencent.mm.sdk.event.n {
    public a0() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        UpdateTopStoryReportSessionIdEvent event = (UpdateTopStoryReportSessionIdEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        e00 e00Var = event.f52267g;
        if (e00Var == null) {
            return false;
        }
        m2.j("MicroMsg.UpdateTopStoryReportSessionIdListener", "update sessionId : " + e00Var.f212671b + ", source : " + e00Var.f212670a, null);
        h94.y yVar = (h94.y) n0.c(h94.y.class);
        String sessionId = e00Var.f212671b;
        kotlin.jvm.internal.o.f(sessionId, "sessionId");
        y yVar2 = (y) yVar;
        yVar2.getClass();
        q3 q3VarAa = yVar2.aa();
        Message messageObtainMessage = yVar2.aa().obtainMessage();
        messageObtainMessage.what = 1005;
        messageObtainMessage.obj = sessionId;
        q3VarAa.sendMessage(messageObtainMessage);
        return false;
    }
}
