package p60;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import r53.b4;

/* loaded from: classes4.dex */
public class q0 implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, com.tencent.mm.modelbase.p0 p0Var) {
        String str2;
        try {
            str2 = p0Var.f66635a.f395284e.f406577d;
        } catch (Throwable unused) {
            str2 = null;
        }
        m2.j("MicroMsg.PluginOpenIM", "OpenIMArchivePopUp fromUser:%s newxml:%s", str2, map);
        String str3 = (String) map.get(".sysmsg.privacy_agreement_url");
        if (x8.K0(str3)) {
            return;
        }
        ((lx0.l) bv4.n0.c(lx0.l.class)).fa().replace(new wx0.e(str2, str3));
    }
}
