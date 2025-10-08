package pa1;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.youtu.sdkkitframework.common.StateEvent;

/* loaded from: classes8.dex */
public class l extends na1.c {
    @Override // na1.a
    public int a() {
        return 4;
    }

    @Override // na1.c
    public void b(lf0.g gVar, na1.d dVar) {
        try {
            int i16 = gVar.getInt(oa.b.LEVEL);
            String strOptString = gVar.optString(StateEvent.Name.MESSAGE);
            if (i16 == 2) {
                m2.j("MicroMsg.NodeJs", strOptString, null);
            } else if (i16 == 3) {
                m2.s("MicroMsg.NodeJs", strOptString, null);
            } else {
                if (i16 != 4) {
                    return;
                }
                m2.e("MicroMsg.NodeJs", strOptString, null);
            }
        } catch (lf0.f e16) {
            m2.e("MicroMsg.NodeToXLog", "execute exception : %s", e16);
            dVar.b(2);
        }
    }
}
