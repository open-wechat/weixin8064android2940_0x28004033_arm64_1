package xu4;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.wcdb.core.Database;

/* loaded from: classes10.dex */
public class s extends com.tencent.matrix.lifecycle.g {
    @Override // com.tencent.matrix.lifecycle.g
    public void a() {
        m2.j("MicroMsg.NewDB", "Entered deep background", null);
        if (r.f427841a.f427850d) {
            Database.purgeAll();
        }
        Database.releaseSQLiteMemory((int) r.f427841a.f427847a);
    }

    @Override // com.tencent.matrix.lifecycle.g
    public void b() {
        m2.j("MicroMsg.NewDB", "Exited deep background", null);
    }
}
