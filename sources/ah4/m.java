package ah4;

import android.util.Base64;
import bv4.n0;
import com.tencent.mm.autogen.events.UpdateGestureProtectInfoEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import java.io.IOException;
import rg0.j1;
import wq4.xt4;

/* loaded from: classes10.dex */
public class m extends com.tencent.mm.sdk.event.n {
    public m() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        xt4 xt4Var = ((UpdateGestureProtectInfoEvent) iEvent).f52258g.f214421a;
        yg4.i.f436637a = -1L;
        wg4.a.f391910a = -1L;
        boolean zJ = yg4.j.j(xt4Var);
        if (zJ) {
            m2.j("MicroMsg.WalletLockInitTask", "tom update PatternLockInfo, sign_len:%d,valid:%b,status:%d,ver:%d", Integer.valueOf(xt4Var.f414634e.f405658d), Boolean.valueOf(zJ), Integer.valueOf(xt4Var.f414635f), Integer.valueOf(xt4Var.f414633d));
            m2.j("MicroMsg.GestureGuardInfoManager", "saveSyncedPatternInfo version: %d, status: %d", Integer.valueOf(xt4Var.f414633d), Integer.valueOf(xt4Var.f414635f));
            r2 r2VarD = j1.u().d();
            if (r2VarD != null) {
                try {
                    r2VarD.w(339990, Base64.encodeToString(xt4Var.toByteArray(), 2));
                    r2VarD.i(true);
                } catch (IOException e16) {
                    m2.n("MicroMsg.GestureGuardInfoManager", e16, "", new Object[0]);
                }
            }
        } else {
            m2.s("MicroMsg.WalletLockInitTask", "UserInfoExt.PatternLockInfo is null or invalid.", null);
        }
        boolean zG = yg4.j.g();
        m2.j("MicroMsg.WalletLockInitTask", "after update gesture server info, isUserSetGesturePwd: %b", Boolean.valueOf(zG));
        yg4.f.b(zG);
        ((sg4.i) ((tg4.k) n0.c(tg4.k.class))).aa().init();
        return false;
    }
}
