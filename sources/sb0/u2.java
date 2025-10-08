package sb0;

import com.tencent.mm.autogen.events.BypCommonBizWebSearchRedDotEvent;
import com.tencent.mm.sdk.event.IEvent;
import kotlin.Result;
import kotlin.ResultKt;

/* loaded from: classes8.dex */
public final class u2 extends com.tencent.mm.sdk.event.n {
    public u2() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        BypCommonBizWebSearchRedDotEvent event = (BypCommonBizWebSearchRedDotEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        byte[] bArr = event.f51365g.f213214a;
        StringBuilder sb6 = new StringBuilder("Received a BypCommonBizWebSearchRedDotEvent, bufferCtxLength: ");
        sb6.append(bArr != null ? Integer.valueOf(bArr.length) : null);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.WebSearchRedDotBYPEventListener", sb6.toString(), null);
        try {
            Result.Companion companion = Result.INSTANCE;
            ((a3) ((tb0.a1) bv4.n0.c(tb0.a1.class))).Ca(new tb0.k1(3001, 8, false, bArr));
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl == null) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.WebSearchRedDotBYPEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
        return true;
    }
}
