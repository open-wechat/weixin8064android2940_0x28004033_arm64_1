package wz0;

import ah0.v;
import bv4.n0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.modelbase.q0;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.Map;
import r53.a4;
import vz0.o0;

/* loaded from: classes.dex */
public final class k implements a4 {
    @Override // r53.a4
    public q0 B6(String str, Map map, p0 p0Var) {
        String str2;
        m2.j("MicroMsg.ExtensionsForUnavailableAccountTip", "consumeNewXml " + str, null);
        if (map != null && (str2 = (String) map.get(".sysmsg.to_username")) != null) {
            m2.j("MicroMsg.ExtensionsForUnavailableAccountTip", "consumeNewXml toUser:".concat(str2), null);
            o0 o0Var = (o0) ((com.tencent.mm.contact.i) n0.c(com.tencent.mm.contact.i.class));
            o0Var.getClass();
            v.N("UnAvailableAccountTips", new vz0.n0(str2, o0Var));
        }
        return null;
    }
}
