package dc3;

import bv4.n0;
import com.tencent.mm.autogen.events.BypNotifyActionEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.n;
import com.tencent.mm.sdk.platformtools.m2;
import dl.k1;
import f60.y;
import g60.k;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.f0;
import wb3.l0;
import wb3.v;
import wq4.ro;
import wq4.so;

/* loaded from: classes9.dex */
public final class a extends n {
    public a() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        Object objM311constructorimpl;
        ft4.f fVarDa;
        ft4.f fVarDa2;
        BypNotifyActionEvent event = (BypNotifyActionEvent) iEvent;
        o.g(event, "event");
        k1 k1Var = event.f51366g;
        try {
            Result.Companion companion = Result.INSTANCE;
            if (k1Var.f213372a == 7) {
                so soVar = new so();
                soVar.parseFrom(k1Var.f213373b);
                m2.j("MicroMsg.NewLife.BypRedDotNotifyEventListener", "notify from bypNewLife, cmdId: " + soVar.f410048d + " cmd_id_set: " + soVar.f410050f + ", bufLen: " + soVar.f410049e.f181696a.length, null);
                if ((soVar.f410048d & 2) > 0 || (soVar.f410050f & 2) > 0) {
                    ro roVar = new ro();
                    roVar.parseFrom(soVar.f410049e.g());
                    int i16 = y.E0;
                    y yVarGa = ((v) ((f60.v) n0.c(f60.v.class))).ga();
                    if (yVarGa != null && (fVarDa = ((l0) yVarGa).da()) != null) {
                        fVarDa.v(new k(roVar.f409202d, 1001, 4, 3));
                    }
                }
                if ((soVar.f410050f & 8) > 0) {
                    int i17 = y.E0;
                    y yVarGa2 = ((v) ((f60.v) n0.c(f60.v.class))).ga();
                    if (yVarGa2 != null && (fVarDa2 = ((l0) yVarGa2).da()) != null) {
                        fVarDa2.v(new g60.n());
                    }
                }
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
        m2.n("MicroMsg.NewLife.BypRedDotNotifyEventListener", thM314exceptionOrNullimpl, "", new Object[0]);
        return true;
    }
}
