package px0;

import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import java.util.Map;
import r53.a4;
import r53.i3;
import rg0.j1;

/* loaded from: classes4.dex */
public class l implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        boolean z16 = x8.f182599a;
        String str2 = "";
        if (str == null) {
            str = "";
        }
        if (!str.equals("SendMsgFailed") || map == null) {
            return null;
        }
        try {
            String str3 = (String) map.get(".sysmsg.SendMsgFailed.newmsgid");
            if (str3 == null) {
                str3 = "";
            }
            String strTrim = str3.trim();
            String str4 = (String) map.get(".sysmsg.SendMsgFailed.tousername");
            if (str4 != null) {
                str2 = str4;
            }
            String strTrim2 = str2.trim();
            m2.j("MicroMsg.openim.OpenIMChatRoomSendMsgFailedNewXmlMsg", "msgId:%s toUsername:%s", strTrim, strTrim2);
            i8 i8VarH2 = ((u1) ((i3) j1.s(i3.class))).Ka().H2(strTrim2, x8.E1(strTrim));
            i8VarH2.C1(5);
            ((u1) ((i3) j1.s(i3.class))).Ka().vb(i8VarH2.getMsgId(), i8VarH2, true);
            return null;
        } catch (Exception e16) {
            m2.e("MicroMsg.openim.OpenIMChatRoomSendMsgFailedNewXmlMsg", "consumeNewXml Exception:%s %s", e16.getClass().getSimpleName(), e16.getMessage());
            return null;
        }
    }
}
