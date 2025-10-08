package my2;

import com.tencent.ilink.CloudSession;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.r0;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.ac;
import yy0.j1;

/* loaded from: classes8.dex */
public final class p implements ac {
    @Override // nt0.ac
    public void D0(p0 addMsgInfo) {
        CloudSession cloudSession;
        kotlin.jvm.internal.o.g(addMsgInfo, "addMsgInfo");
        String strG = j1.g(addMsgInfo.f66635a.f395287h);
        kotlin.jvm.internal.o.f(strG, "skstringToString(...)");
        Map mapC = da.c(strG, "sysmsg", null);
        kotlin.jvm.internal.o.f(mapC, "parseXml(...)");
        Object obj = mapC.get(".sysmsg.mmilinkcloudnewxml.base64msg");
        kotlin.jvm.internal.o.d(obj);
        String str = (String) obj;
        if (x8.K0(str)) {
            m2.e("MicroMsg.ILinkCloudSysMsgListener", "mmilinkcloudnewxml.base64msg is null", null);
            return;
        }
        f0 f0Var = f0.f307728a;
        byte[] bytes = str.getBytes(wk5.c.f393260a);
        kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
        synchronized (f0.f307730c) {
            if (f0.f307729b && (cloudSession = f0.f307733f) != null) {
                cloudSession.receiveCloudNotify(bytes);
            }
        }
    }

    @Override // nt0.ac
    public void U0(r0 r0Var) {
    }
}
