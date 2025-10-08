package ti1;

import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCLong;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lti1/f0;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCLong;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "<init>", "()V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class f0 implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCLong iPCLong = (IPCLong) obj;
        StringBuilder sb6 = new StringBuilder("ipc AutoLightPushTask: ");
        sb6.append(iPCLong != null ? Long.valueOf(iPCLong.f64405d) : null);
        m2.j("MicroMsg.proc.LightPushServiceImpl", sb6.toString(), null);
        try {
            ((q0) ((co4.q) bv4.n0.c(co4.q.class))).Ca();
            m2.j("MicroMsg.proc.LightPushServiceImpl", "ipc AutoLightPushTask Done", null);
            if (rVar != null) {
                rVar.a(new IPCBoolean(true));
            }
        } catch (Exception e16) {
            m2.s("MicroMsg.proc.LightPushServiceImpl", "ipc onCallback err: " + e16.getMessage(), null);
        }
    }
}
