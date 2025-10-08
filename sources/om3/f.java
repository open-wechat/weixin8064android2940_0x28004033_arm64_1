package om3;

import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.rtos.WeChatApi;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lom3/f;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/ipcinvoker/type/IPCVoid;", "Landroid/os/Bundle;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes10.dex */
public final class f implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        m2.j("MicroMsg.Rtos.IPCASyncInvokeTask_GetLicenceInfo", "invoke GetLicenceInfo", null);
        sm3.x xVarA = sm3.x.f357531k.a();
        e eVar = new e(rVar);
        xVarA.getClass();
        if (!xVarA.f357536d) {
            m2.s("MicroMsg.Rtos.RtosWatchService", "getLicenceInfo but noe init", null);
            return;
        }
        m2.j("MicroMsg.Rtos.RtosWatchService", "getLicenceInfo", null);
        xVarA.f357539g = eVar;
        WeChatApi weChatApi = xVarA.f357534b;
        if (weChatApi != null) {
            weChatApi.requireLogin("");
        }
        e4 e4Var = xVarA.f357535c;
        if (e4Var != null) {
            e4Var.c(10000L, 10000L);
        }
    }
}
