package om3;

import com.tencent.mm.ipcinvoker.type.IPCInteger;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/j;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCInteger;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes10.dex */
public final class j implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        IPCInteger iPCInteger = (IPCInteger) obj;
        StringBuilder sb6 = new StringBuilder("invoke init service from ");
        sb6.append(iPCInteger != null ? Integer.valueOf(iPCInteger.f64404d) : null);
        m2.j("MicroMsg.Rtos.IPCASyncInvokeTask_InitService", sb6.toString(), null);
        sm3.x.f357531k.a().b();
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }
}
