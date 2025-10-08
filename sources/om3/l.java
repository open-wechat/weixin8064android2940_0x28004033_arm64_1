package om3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.rtos.WeChatApi;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/l;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes10.dex */
public final class l implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) throws InterruptedException {
        Bundle bundle = (Bundle) obj;
        Integer numValueOf = bundle != null ? Integer.valueOf(bundle.getInt(StateEvent.Name.ERROR_CODE)) : null;
        m2.j("MicroMsg.Rtos.IPCASyncInvokeTask_RtosClose", "invoke RtosClose " + numValueOf, null);
        if ((numValueOf == null || numValueOf.intValue() != 11) && ((numValueOf == null || numValueOf.intValue() != 9) && (numValueOf == null || numValueOf.intValue() != 13))) {
            sm3.p pVar = sm3.x.f357531k;
            sm3.x xVarA = pVar.a();
            if (xVarA.f357536d) {
                WeChatApi weChatApi = xVarA.f357534b;
                if (weChatApi != null) {
                    weChatApi.cancelLogin();
                }
                m2.j("MicroMsg.Rtos.RtosWatchService", "sleep 1s for sending cancel login", null);
                Thread.sleep(1000L);
            } else {
                m2.j("MicroMsg.Rtos.RtosWatchService", "already close", null);
            }
            pVar.a().a();
        }
        if (rVar != null) {
            rVar.a(new IPCVoid());
        }
    }
}
