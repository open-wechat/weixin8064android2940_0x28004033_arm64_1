package sm3;

import android.os.Bundle;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wechat.rtos.WeChatApi;

/* loaded from: classes10.dex */
public final class u implements com.tencent.mm.ipcinvoker.r {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ x f357528d;

    public u(x xVar) {
        this.f357528d = xVar;
    }

    @Override // com.tencent.mm.ipcinvoker.r
    public void a(Object obj) {
        Bundle bundle = (Bundle) obj;
        int i16 = bundle.getInt("code");
        x xVar = this.f357528d;
        if (i16 != 0) {
            m2.s("MicroMsg.Rtos.RtosWatchService", "handshake cgi failed " + i16, null);
            q qVar = xVar.f357538f;
            if (qVar != null) {
                ((om3.c) qVar).a(false, "");
            }
            xVar.f357538f = null;
        }
        WeChatApi weChatApi = xVar.f357534b;
        if (weChatApi != null) {
            weChatApi.cloudHandShakeEnd(i16, bundle.getInt("taskid"), bundle.getString("handshke"));
        }
    }
}
