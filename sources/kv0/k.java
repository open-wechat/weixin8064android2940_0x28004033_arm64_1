package kv0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes7.dex */
public class k extends c {
    @Override // kv0.c
    public boolean b() {
        Map map = this.f294188a;
        if (map == null) {
            m2.e("MicroMsg.FinderChatSystemaNewXmlMsg", "[parseXml] values == null ", null);
            return false;
        }
        Object[] objArr = new Object[2];
        String str = this.f294191d;
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[0] = str;
        objArr[1] = Integer.valueOf(map.size());
        m2.j("MicroMsg.FinderChatSystemaNewXmlMsg", "[parseXml] type:%s, values size:%s", objArr);
        if (map.containsKey(".sysmsg.SysMsgContent")) {
            String str2 = (String) map.get(".sysmsg.SysMsgContent");
            this.f294190c = str2 != null ? str2 : "";
        }
        m2.j("MicroMsg.FinderChatSystemaNewXmlMsg", "appText = " + this.f294190c, null);
        return false;
    }
}
