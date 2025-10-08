package jp3;

import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import nt0.b2;
import r53.b4;

/* loaded from: classes.dex */
public class v0 implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        if (map != null) {
            if (!b2.X()) {
                m2.j("WeChatServiceChooseListener", "showWCOpenService onNewXmlReceived, isWeChatUser = no.", null);
                return;
            }
            String str2 = (String) map.get(".sysmsg.showWCOpenService.deviceid");
            if (x8.K0(str2)) {
                m2.j("WeChatServiceChooseListener", "showWCOpenService onNewXmlReceived, deviceUUIdStr = null.", null);
            } else if (vc5.h.f380943a.a(str2, vn.w0.k(), "showWCOpenService", false)) {
                oq4.l.j(a3.f181960a, "setting", ".ui.setting.SettingsManageFindOtherServiceUI", new Intent(), null);
            }
        }
    }
}
