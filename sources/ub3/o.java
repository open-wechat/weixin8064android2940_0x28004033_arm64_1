package ub3;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.service.m5;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import fl4.v;
import rg0.j1;

/* loaded from: classes9.dex */
public class o extends com.tencent.mm.sdk.event.n {
    public o() {
        super(0);
    }

    @Override // com.tencent.mm.sdk.event.n
    public boolean callback(IEvent iEvent) {
        if (((el4.n) ((v) n0.c(v.class))).fa("labs_nearbylife")) {
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("LifeAppLatestVersionValue", 0);
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_LIFE_APP_PRE_LOAD_LAST_REQUEST_VERSION_INT;
            int iR = r2VarD.r(y2Var, 0);
            m2.j("MicroMsg.SubCoreNearby", "checkLifeAroundPreload lifeAroundLatestVersion %d lastRequestLifeAroundVersion %d", Integer.valueOf(iB), Integer.valueOf(iR));
            if (iB > iR) {
                int iB2 = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("LifeAppPrefetchTimeThreshold", 259200);
                r2 r2VarD2 = j1.u().d();
                y2 y2Var2 = y2.USERINFO_LIFE_APP_PRE_LOAD_LAST_REQUEST_TIME_LONG;
                long jT = r2VarD2.t(y2Var2, 0L);
                m2.j("MicroMsg.SubCoreNearby", "checkLifeAroundPreload lastRequestLifeAroundTime %d lifeAroundPreloadInterval %d", Long.valueOf(jT), Integer.valueOf(iB2));
                if (System.currentTimeMillis() - jT > iB2 * 1000) {
                    try {
                        m2.j("MicroMsg.SubCoreNearby", "checkLifeAroundPreload", null);
                        j1.u().d().x(y2Var, Integer.valueOf(iB));
                        j1.u().d().x(y2Var2, Long.valueOf(System.currentTimeMillis()));
                        ((el4.n) ((v) n0.c(v.class))).getClass();
                        ((m5) n0.c(m5.class)).t7(dl4.q.f214902c.b("labs_nearbylife").field_WeAppUser, 0);
                        ql3.f.INSTANCE.idkeyStat(863L, 30L, 1L, false);
                    } catch (Exception unused) {
                    }
                }
            }
        } else {
            m2.j("MicroMsg.SubCoreNearby", "checkLifeAroundPreload welab not open", null);
        }
        return false;
    }
}
