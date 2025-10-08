package wg3;

import com.tencent.mm.ipcinvoker.k0;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import rg0.j1;

/* loaded from: classes6.dex */
public class c implements k0 {
    @Override // com.tencent.mm.ipcinvoker.k0
    public Object invoke(Object obj) {
        String str = (String) j1.u().d().m(y2.USERINFO_EXT_BIND_XMAIL_STRING_SYNC, null);
        m2.j("MicroMsg.GetBindMailTask", "last bind xmail %s", str);
        int iQ = j1.u().d().q(9, 0);
        m2.j("MicroMsg.GetBindMailTask", "bindXMail %s, bindQQ %d, extUserStatus %d", str, Integer.valueOf(iQ), Integer.valueOf(j1.u().d().r(y2.USERINFO_EXT_USER_STATUS_INT_SYNC, 0)));
        if (x8.K0(str)) {
            if (iQ != 0) {
                str = iQ + "@qq.com";
            } else {
                str = "";
            }
        }
        return new IPCString(str);
    }
}
