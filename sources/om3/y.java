package om3;

import bv4.n0;
import com.tencent.mm.autogen.events.RtosCancelLoginEvent;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lom3/y;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class y implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        m2.j("MicroMsg.Rtos.IPCSyncInvokeTask_CancelLogin", "invoke CancelLogin", null);
        ((sm3.l) ((mm3.e) n0.c(mm3.e.class))).getClass();
        m2.j("MicroMsg.Rtos.RtosServiceImpl", "cancelLogin", null);
        new RtosCancelLoginEvent().e();
        return new IPCVoid();
    }
}
