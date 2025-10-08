package p61;

import bv4.n0;
import com.tencent.mm.feature.appbrand.support.c0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.plugin.appbrand.appusage.c1;
import com.tencent.mm.plugin.appbrand.appusage.j0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lp61/r;", "Lcom/tencent/mm/ipcinvoker/i;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-appbrand-integration_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes8.dex */
public final class r implements com.tencent.mm.ipcinvoker.i<IPCVoid, IPCVoid> {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        m2.j("MicroMsg.JsApiUpdateCommonUsedList", "fetchNextPageFromServer", null);
        if (!j0.f()) {
            m2.j("MicroMsg.JsApiUpdateCommonUsedList", "not support fetch common used we app", null);
            return;
        }
        yr.j jVar = (yr.j) n0.c(yr.j.class);
        long jCurrentTimeMillis = System.currentTimeMillis();
        ((c0) jVar).getClass();
        c1.G0().s0(jCurrentTimeMillis, true, null, 10, 0);
    }
}
