package oz;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import rg0.i2;
import rg0.j1;

/* loaded from: classes.dex */
public class g implements i2 {
    @Override // rg0.i2
    public void Cf(int i16) {
        oy1.e eVarHb = oy1.e.Hb();
        eVarHb.getClass();
        try {
            m2.j("MicroMsg.ExptService", "client upgrade now, reset last update time. previous version [%d]", Integer.valueOf(i16));
            j1.u().d().x(y2.USERINFO_GET_EXPT_LAST_TIME_SEC_INT, 0);
            eVarHb.aa(3);
            eVarHb.ic(false);
            eVarHb.Mc(3);
        } catch (Exception e16) {
            m2.n("MicroMsg.ExptService", e16, "onAccountInitialized error[%s]", e16.toString());
        }
    }
}
