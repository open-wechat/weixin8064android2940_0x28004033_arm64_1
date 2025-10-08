package dz0;

import com.tencent.pigeon.mm_foundation.FlutterCgiFinderExtInfo;
import com.tencent.pigeon.mm_foundation.FlutterCgiRequest;

/* loaded from: classes7.dex */
public final class r9 extends com.tencent.mm.modelbase.i {
    public r9(FlutterCgiRequest flutterRequest, FlutterCgiFinderExtInfo extInfo) {
        kotlin.jvm.internal.o.g(flutterRequest, "flutterRequest");
        kotlin.jvm.internal.o.g(extInfo, "extInfo");
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66574a = new s9(flutterRequest.getData(), flutterRequest.getFuncId(), extInfo);
        lVar.f66575b = new u9(true);
        lVar.f66577d = (int) flutterRequest.getFuncId();
        lVar.f66576c = flutterRequest.getUri();
        lVar.f66578e = 0;
        lVar.f66579f = 0;
        lVar.f66583j = flutterRequest.getLongPolling();
        lVar.f66584k = (int) flutterRequest.getLongPollingTimeout();
        k(lVar.a());
    }
}
