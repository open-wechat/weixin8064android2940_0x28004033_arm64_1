package ub0;

import bv4.n0;
import com.tencent.mm.autogen.events.FinderRedDotEraseEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.wc;
import kotlin.Result;
import kotlin.ResultKt;
import oh5.f0;
import sb0.a3;
import tb0.a1;
import tb0.e1;

/* loaded from: classes9.dex */
public final class t extends com.tencent.mm.sdk.event.n {
    public t() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        FinderRedDotEraseEvent event = (FinderRedDotEraseEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        wc wcVar = event.f51663g;
        int i16 = wcVar.f214462a.field_ctrType;
        if (i16 < 500000 || i16 >= 599999) {
            m2.j("MicroMsg.WebSearchRedDotEraseEventListener", "Received a FinderRedDotEraseEvent, but not WebSearch-type.", null);
        } else {
            m2.j("MicroMsg.WebSearchRedDotEraseEventListener", "Received a FinderRedDotEraseEvent, and it's WebSearch-type.", null);
            try {
                Result.Companion companion = Result.INSTANCE;
                ((a3) ((a1) n0.c(a1.class))).Ca(new e1(wcVar.f214462a, wcVar.f214463b));
                objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
            } catch (Throwable th6) {
                Result.Companion companion2 = Result.INSTANCE;
                objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
            }
            Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
            if (thM314exceptionOrNullimpl != null) {
                m2.n("MicroMsg.WebSearchRedDotEraseEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
            }
        }
        return false;
    }
}
