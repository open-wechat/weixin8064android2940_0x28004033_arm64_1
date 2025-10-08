package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiRequest;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class o9 extends com.tencent.mm.modelbase.i {
    public o9(FlutterCgiRequest flutterRequest) {
        kotlin.jvm.internal.o.g(flutterRequest, "flutterRequest");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new t9(flutterRequest.getData());
        lVar.f66575b = new u9(false, 1, null);
        lVar.f66577d = (int) flutterRequest.getFuncId();
        lVar.f66576c = flutterRequest.getUri();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66583j = flutterRequest.getLongPolling();
        lVar.f66584k = (int) flutterRequest.getLongPollingTimeout();
        k(lVar.a());
    }

    public final Object p(Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        ma5.g gVarJ = j();
        gVarJ.K(new n9(rVar));
        rVar.l(new m9(gVarJ));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }
}
