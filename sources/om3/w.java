package om3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.rtos.WeChatApi;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import kotlin.Metadata;
import wk5.i0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/w;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class w implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        WeChatApi weChatApi;
        Bundle bundle = (Bundle) obj;
        m2.j("MicroMsg.Rtos.IPCSyncInvokeTask_OnGetTicketEvent", "invoke OnGetTicketEvent", null);
        int i16 = bundle != null ? bundle.getInt("error_type", 0) : 0;
        int i17 = bundle != null ? bundle.getInt(StateEvent.Name.ERROR_CODE, 0) : 0;
        sm3.x xVarA = sm3.x.f357531k.a();
        xVarA.getClass();
        m2.j("MicroMsg.Rtos.RtosWatchService", "onGetTicketEvent errorType:" + i16 + " errorCode:" + i17, null);
        if (i17 != 0 && (weChatApi = xVarA.f357534b) != null) {
            weChatApi.onGetOAuthTicket(i16, i17, "", i0.k(""));
        }
        return new IPCVoid();
    }
}
