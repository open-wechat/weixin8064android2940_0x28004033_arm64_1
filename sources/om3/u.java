package om3;

import android.os.Bundle;
import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCVoid;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.rtos.WeChatApi;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/u;", "Lcom/tencent/mm/ipcinvoker/k0;", "Landroid/os/Bundle;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class u implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        Bundle bundle = (Bundle) obj;
        m2.j("MicroMsg.Rtos.IPCSyncInvokeTask_HandleVoIPEvent", "invoke HandleVoIPEvent", null);
        int i16 = bundle != null ? bundle.getInt("voip_status", 0) : 0;
        boolean z16 = bundle != null ? bundle.getBoolean("voip_is_video") : false;
        String string = bundle != null ? bundle.getString("voip_talkername") : null;
        String string2 = bundle != null ? bundle.getString("voip_nickname") : null;
        String string3 = bundle != null ? bundle.getString("voip_avatar") : null;
        boolean z17 = bundle != null ? bundle.getBoolean("voip_is_outcall") : false;
        sm3.x xVarA = sm3.x.f357531k.a();
        if (xVarA.f357536d) {
            WeChatApi weChatApi = xVarA.f357534b;
            if (weChatApi != null) {
                weChatApi.notifyVoIPEvent(i16, z16, string, string2, string3, z17);
            }
        } else {
            m2.s("MicroMsg.Rtos.RtosWatchService", "handleVoIPEvent but not init", null);
        }
        return new IPCVoid();
    }
}
