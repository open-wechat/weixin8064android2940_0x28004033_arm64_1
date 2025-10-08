package om3;

import bv4.n0;
import com.tencent.mm.autogen.events.ShortcutVoipControllerEvent;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lom3/q;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class q implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        m2.j("MicroMsg.Rtos.IPCSyncInvokeTask_AnswerVoIP", "invoke AnswerVoIP", null);
        ((kb0.p) ((lb0.m) n0.c(lb0.m.class))).getClass();
        fd4.f.f227962f = true;
        ShortcutVoipControllerEvent shortcutVoipControllerEvent = new ShortcutVoipControllerEvent();
        shortcutVoipControllerEvent.f52120g.f213615a = 1;
        shortcutVoipControllerEvent.e();
        return new IPCVoid();
    }
}
