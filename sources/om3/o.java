package om3;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCBoolean;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.rtos.WeChatApi;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/o;", "Lcom/tencent/mm/ipcinvoker/k0;", "Lcom/tencent/mm/ipcinvoker/type/IPCBoolean;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class o implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        WeChatApi weChatApi;
        nm3.a aVar;
        IPCBoolean iPCBoolean = (IPCBoolean) obj;
        m2.j("MicroMsg.Rtos.IPCSyncINvokeTask_OnForegroundChange", "invoke OnForegroundChange", null);
        sm3.x xVarA = sm3.x.f357531k.a();
        Boolean boolValueOf = iPCBoolean != null ? Boolean.valueOf(iPCBoolean.f64400d) : null;
        xVarA.getClass();
        m2.j("MicroMsg.Rtos.RtosWatchService", "isForeground: " + boolValueOf, null);
        if (kotlin.jvm.internal.o.b(boolValueOf, Boolean.TRUE) && (aVar = xVarA.f357533a) != null) {
            nm3.d dVar = (nm3.d) aVar;
            m2.j("MicroMsg.Rtos.RtosBCChannel", "onForeground", null);
            dVar.f312751j.a();
            if (!dVar.f312750i && !dVar.f312749h && dVar.g()) {
                dVar.d();
            }
        }
        if (boolValueOf != null && (weChatApi = xVarA.f357534b) != null) {
            weChatApi.notifyForegroundChanged(boolValueOf.booleanValue());
        }
        return new IPCVoid();
    }
}
