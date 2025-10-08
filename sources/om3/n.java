package om3;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.wechat.rtos.WeChatApi;
import gl.d4;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import wk5.i0;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lom3/n;", "Lcom/tencent/mm/ipcinvoker/j;", "Landroid/os/Bundle;", "<init>", "()V", "feature-exdevice_release"}, k = 1, mv = {1, 9, 0})
@ve0.a
/* loaded from: classes10.dex */
public final class n implements com.tencent.mm.ipcinvoker.j {
    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, com.tencent.mm.ipcinvoker.r rVar) {
        Bundle bundle = (Bundle) obj;
        m2.j("MicroMsg.Rtos.IPCASyncInvokeTask_RtosLogin", "invoke login", null);
        String string = bundle != null ? bundle.getString(d4.COL_USERNAME) : null;
        String string2 = bundle != null ? bundle.getString("ticket") : null;
        h0 h0Var = new h0();
        h0Var.f292782d = new Bundle();
        if (x8.K0(string2)) {
            m2.s("MicroMsg.Rtos.IPCASyncInvokeTask_RtosLogin", "ticket is empty", null);
            if (rVar != null) {
                rVar.a(h0Var.f292782d);
                return;
            }
            return;
        }
        sm3.x xVarA = sm3.x.f357531k.a();
        m mVar = new m(h0Var, rVar);
        xVarA.getClass();
        if (!xVarA.f357536d) {
            m2.s("MicroMsg.Rtos.RtosWatchService", "inited but not init", null);
            return;
        }
        xVarA.f357540h = mVar;
        m2.j("MicroMsg.Rtos.RtosWatchService", "onGetOAuthTicket " + string + "  " + string2, null);
        WeChatApi weChatApi = xVarA.f357534b;
        if (weChatApi != null) {
            weChatApi.onGetOAuthTicket(0, 0, string, string2 != null ? i0.k(string2) : null);
        }
    }
}
