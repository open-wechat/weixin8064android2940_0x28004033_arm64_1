package uz2;

import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import dl.k1;
import dz0.w6;
import kotlin.Result;
import kotlin.ResultKt;
import wq4.qo;
import wq4.so;

/* loaded from: classes8.dex */
public final class c extends com.tencent.mm.sdk.event.n {
    public c() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        BypNotifyActionEvent event = (BypNotifyActionEvent) iEvent;
        kotlin.jvm.internal.o.g(event, "event");
        k1 k1Var = event.f51366g;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (k1Var.f213372a == 4) {
                m2.j("MicroMsg.BypRedDotNotifyEventListener", "notify from bypFinder", null);
                so soVar = new so();
                soVar.parseFrom(k1Var.f213373b);
                if (soVar.f410048d == 1) {
                    qo qoVar = new qo();
                    qoVar.parseFrom(soVar.f410049e.g());
                    ((w6) bv4.n0.c(w6.class)).N.e((int) qoVar.f408411d, 11);
                }
            }
            objM311constructorimpl = Result.m311constructorimpl(oh5.f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl != null) {
            m2.n("MicroMsg.BypRedDotNotifyEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
        }
        return true;
    }
}
