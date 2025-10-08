package gl0;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lgl0/d1;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes11.dex */
public final class d1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) {
        IPCBoolean data = (IPCBoolean) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        boolean z16 = data.f64400d;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcLifeTasks", "ipc CheckAliveTask, checkAlive=" + z16, null);
        if (z16) {
            t0 t0Var = t0.f254212k;
            t0Var.getClass();
            if (com.tencent.mm.sdk.platformtools.a3.s()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.AccMonitor", "#postCheckAlive", null);
                t0Var.f254214b = 0;
                q3.j(q3.f254185t, 10000L, null, 2, null);
            }
        }
        p1 p1VarA = p1.f254161d.a();
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        boolean zJ = p1VarA.j(PROCESS_MAIN);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcLifeTasks", "ipc CheckAliveTask done, isMainProcAlive=" + zJ, null);
        if (zJ) {
            try {
                callback.a(new IPCVoid());
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.proc.ProcLifeTasks", "ipc onCallback err: " + e16.getMessage(), null);
            }
        }
    }
}
