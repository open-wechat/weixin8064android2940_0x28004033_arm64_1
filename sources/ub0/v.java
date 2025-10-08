package ub0;

import bv4.n0;
import com.tencent.mm.autogen.events.FinderRedDotExpirationEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.xc;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import sb0.a3;
import tb0.a1;
import tb0.f1;

/* loaded from: classes9.dex */
public final class v extends com.tencent.mm.sdk.event.n {
    public v() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        FinderRedDotExpirationEvent event = (FinderRedDotExpirationEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        xc xcVar = event.f51664g;
        int i16 = xcVar.f214571a.field_ctrType;
        if (i16 < 500000 || i16 >= 599999) {
            m2.j("MicroMsg.WebSearchRedDotExpirationEventListener", "Received a FinderRedDotExpirationEvent, but not WebSearch-type.", null);
        } else {
            m2.j("MicroMsg.WebSearchRedDotExpirationEventListener", "Received a FinderRedDotExpirationEvent, and it's WebSearch-type.", null);
            try {
                Result.Companion companion = Result.INSTANCE;
                ((a3) ((a1) n0.c(a1.class))).Ca(new f1(xcVar.f214571a));
                objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.n("MicroMsg.WebSearchRedDotExpirationEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
            }
        }
        return false;
    }
}
