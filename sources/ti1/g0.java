package ti1;

import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import dv0.f2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lti1/g0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class g0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        f2 f2VarDa;
        IPCVoid data = (IPCVoid) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        m2.j("MicroMsg.proc.LightPushServiceImpl", "IpcLightPushNotify done", null);
        eo4.f fVar = (eo4.f) bv4.n0.c(eo4.f.class);
        if (fVar == null || (f2VarDa = ((com.tencent.mm.plugin.zero.y0) fVar).da()) == null) {
            return;
        }
        m2.j("MicroMsg.SyncService", "triggerLightPushSync", null);
        f2VarDa.e(null, "triggerLightPushSync");
    }
}
