package r10;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import rg0.i2;
import rg0.j1;

/* loaded from: classes.dex */
public class i implements i2 {
    @Override // rg0.i2
    public void Cf(int i16) {
        if (z.f182623h != i16) {
            m2.j("MicroMsg.FTS.PluginFTS", "upgrade reset rebuild times to 3", null);
            j1.i();
            j1.u().d().x(y2.USERINFO_FTS_MASTER_DB_CORRUPT_REBUILD_TIME_INT_SYNC, 5);
            j1.i();
            j1.u().d().x(y2.USERINFO_FTS_MASTER_DB_CORRUPT_REBUILD_UPDATE_TIME_LONG_SYNC, Long.valueOf(System.currentTimeMillis()));
            return;
        }
        j1.i();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FTS_MASTER_DB_CORRUPT_REBUILD_UPDATE_TIME_LONG_SYNC;
        long jT = r2VarD.t(y2Var, 0L);
        if (System.currentTimeMillis() - jT <= 86400000) {
            m2.j("MicroMsg.FTS.PluginFTS", "no need reset rebuild times to 3 %s preVersion %s", Long.valueOf(jT), Integer.valueOf(i16));
            return;
        }
        m2.j("MicroMsg.FTS.PluginFTS", "one day reset rebuild times to 3", null);
        j1.i();
        j1.u().d().x(y2.USERINFO_FTS_MASTER_DB_CORRUPT_REBUILD_TIME_INT_SYNC, 5);
        j1.i();
        j1.u().d().x(y2Var, Long.valueOf(System.currentTimeMillis()));
    }
}
