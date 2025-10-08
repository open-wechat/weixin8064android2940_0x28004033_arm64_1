package gl0;

import android.text.TextUtils;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.z9;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lgl0/b1;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCString;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "plugin-performance_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class b1 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r callback) throws InterruptedException {
        IPCString data = (IPCString) obj;
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(callback, "callback");
        if (!TextUtils.isEmpty(data.f64406d)) {
            p1 p1VarA = p1.f254161d.a();
            String value = data.f64406d;
            kotlin.jvm.internal.o.f(value, "value");
            p1VarA.a(value);
        }
        p1 p1VarA2 = p1.f254161d.a();
        String PROCESS_MAIN = z9.f182649a;
        kotlin.jvm.internal.o.f(PROCESS_MAIN, "PROCESS_MAIN");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.proc.ProcLifeTasks", "ipc IpcDisconnectTask done, isMainProcAlive=" + p1VarA2.j(PROCESS_MAIN), null);
    }
}
