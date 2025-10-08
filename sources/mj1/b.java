package mj1;

import bv4.n0;
import com.tencent.mm.modelbase.m0;
import com.tencent.mm.modelbase.p0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.w6;
import java.util.Map;
import kj1.v;
import kj1.y;
import r53.b4;
import rd5.t0;

/* loaded from: classes7.dex */
public class b implements b4 {
    @Override // r53.b4
    public void Y(String str, Map map, p0 p0Var) {
        String str2;
        Object obj;
        if (!str.equals("functionmsg") || (str2 = (String) map.get(".sysmsg.functionmsg.businessid")) == null) {
            return;
        }
        ((y) n0.c(y.class)).f290558d.getClass();
        if (!str2.equals("20002") || (obj = p0Var.f66641g) == null) {
            return;
        }
        byte[] bArrG = ((m0) obj).f66597a.f414489e.g();
        ((y) n0.c(y.class)).f290558d.getClass();
        String strO = new r6(new r6(v.d()), "blackWhite").o();
        if (w6.k(strO)) {
            w6.h(strO);
        }
        w6.e(strO);
        w6.T(strO, bArrG, 0, bArrG.length);
        m2.j("BoxNewXmlReceived", "[onNewXmlReceived] bytesLen: %s", Integer.valueOf(bArrG.length));
        ((t0) t0.f344539d).h(new a(this, bArrG), "box.HotWordSearchModel");
    }
}
