package mk1;

import bu0.v0;
import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import cv.w0;
import dl.k1;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;

/* loaded from: classes8.dex */
public final class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        BypNotifyActionEvent event = (BypNotifyActionEvent) iEvent;
        o.g(event, "event");
        k1 k1Var = event.f51366g;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (k1Var.f213372a == 9 && w0.f206343a.j()) {
                m2.j("MicroMsg.BypListenRedDotNotifyEventListener", "notify from bypBiz dataSize = " + k1Var.f213373b.length, null);
                v0 v0Var = v0.f17957a;
                byte[] data = k1Var.f213373b;
                o.f(data, "data");
                v0.f17958b.e(data);
            }
            objM311constructorimpl = Result.m311constructorimpl(f0.f319900a);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
        if (thM314exceptionOrNullimpl == null) {
            return true;
        }
        m2.n("MicroMsg.BypListenRedDotNotifyEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
        return true;
    }
}
