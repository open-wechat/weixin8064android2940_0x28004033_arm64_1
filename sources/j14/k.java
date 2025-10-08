package j14;

import com.tencent.mm.sdk.platformtools.m2;
import i14.g0;

/* loaded from: classes10.dex */
public class k implements a65.a {
    @Override // a65.a
    public Object call(Object obj) {
        h65.b bVar = (h65.b) obj;
        String strE = g0.e(1);
        String strD = g0.d(1);
        boolean zI = dd5.a.i(strD);
        boolean zI2 = dd5.a.i(strE);
        m2.j("MicroMsg.SoterProcessAuthkeyNameFunc", "need change authkey, new:[%s, %s], old:[%s, %s]", strD, Boolean.valueOf(zI), strE, Boolean.valueOf(zI2));
        if (!zI && zI2) {
            md5.d.b().a().put(1, strE);
        } else if (zI && zI2) {
            m2.j("MicroMsg.SoterProcessAuthkeyNameFunc", "remove old ak", null);
            dd5.a.s(strE, false);
        }
        dd5.a.s(g0.e(2), false);
        dd5.a.s(g0.e(3), false);
        return bVar;
    }
}
