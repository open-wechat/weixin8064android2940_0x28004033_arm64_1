package q53;

import android.util.Base64;
import com.tencent.mm.autogen.events.UpdateExtDeviceEvent;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Iterator;
import java.util.Map;
import r53.b4;

/* loaded from: classes6.dex */
public final class r implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        if (!kotlin.jvm.internal.o.b("PushLoginUrlAutoLoginSwitchUpdate", str) || map == null) {
            return;
        }
        String str2 = (String) map.get(".sysmsg.PushLoginUrlAutoLoginSwitchUpdate.deviceid");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        int iD1 = x8.D1((String) map.get(".sysmsg.PushLoginUrlAutoLoginSwitchUpdate.setting"), 0);
        m2.j("MicroMsg.PushLoginUrlAutoLoginSwitchUpdateNewXmlReceived", "receive xml, deviceid:" + str2 + ", setting:" + iD1, null);
        boolean z17 = iD1 == 1;
        try {
            Iterator it = i.N().iterator();
            while (it.hasNext()) {
                k kVar = (k) it.next();
                if (x8.D0(Base64.encodeToString(kVar.f400914e.f181696a, 2), str2)) {
                    kVar.L = z17;
                    new UpdateExtDeviceEvent().e();
                    return;
                }
            }
        } catch (Exception e16) {
            m2.e("MicroMsg.NetSceneGetOnlineInfo", "updateAutoLoginStatus %s, %s", e16.getClass().getSimpleName(), e16.getMessage());
        }
    }
}
