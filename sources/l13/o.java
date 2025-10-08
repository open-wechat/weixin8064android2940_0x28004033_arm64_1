package l13;

import bv4.n0;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import iw1.d0;
import iw1.e0;
import rg0.j1;

/* loaded from: classes6.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        int iSa = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_hongbao_android_time_limit_promo_percentage, -1);
        int iSa2 = ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_hongbao_android_time_limit_promo_unix_timestamp, 0);
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_WALLET_HB_GETTIMELIMITPROMOT_TIMESTAMP_INT_SYNC;
        int iIntValue = ((Integer) r2VarD.m(y2Var, -1)).intValue();
        m2.j("MicroMsg.GetTimeLimitPromotBlindBox", "new: [%s, %s], old: %s", Integer.valueOf(iSa2), Integer.valueOf(iSa), Integer.valueOf(iIntValue));
        if (iSa2 > iIntValue) {
            j1.u().d().x(y2Var, Integer.valueOf(iSa2));
            j1.u().d().x(y2.USERINFO_WALLET_HB_GETTIMELIMITPROMOT_PERCENT_INT_SYNC, Integer.valueOf(iSa));
        }
        return false;
    }
}
