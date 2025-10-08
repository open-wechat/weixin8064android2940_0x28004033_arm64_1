package com.tencent.mm.plugin.fts;

import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.r6;
import rg0.j1;

/* loaded from: classes9.dex */
public class j0 extends fs2.c {

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ d0 f129224n;

    public j0(d0 d0Var) {
        this.f129224n = d0Var;
    }

    @Override // fs2.c
    public String getName() {
        return "InitSearchTask";
    }

    @Override // fs2.c
    public boolean i() {
        j1.i();
        r2 r2VarD = j1.u().d();
        y2 y2Var = y2.USERINFO_FTS_MASTER_DB_VERISON_INT_SYNC;
        if (2 != ((Integer) r2VarD.m(y2Var, 0)).intValue()) {
            o.f();
            j1.i();
            j1.u().d().x(y2Var, 2);
        }
        j1.i();
        r6 r6Var = new r6(j1.u().h(), "IndexMicroMsg.db");
        if (r6Var.m()) {
            r6Var.l();
        } else {
            m2.j("MicroMsg.FTS.PluginFTS", "not exist fts3DBFile %s", r6Var.o());
        }
        j1.i();
        r6 r6Var2 = new r6(j1.u().h(), "FTS5IndexMicroMsg.db");
        if (r6Var2.m()) {
            r6Var2.l();
        } else {
            m2.j("MicroMsg.FTS.PluginFTS", "not exist fts5DBUnEncrypt %s", r6Var2.o());
        }
        j1.i();
        r6 r6Var3 = new r6(j1.u().h(), "FTS5IndexMicroMsg_encrypt.db");
        j1.i();
        r6 r6Var4 = new r6(j1.u().g());
        StringBuilder sb6 = new StringBuilder();
        j1.i();
        sb6.append(j1.u().h());
        sb6.append("enFavorite.db");
        r6 r6Var5 = new r6(sb6.toString());
        m2.j("MicroMsg.FTS.PluginFTS", "ftsEncryptDB:%s mainEncryptDB:%s favEncryptDB:%s", x8.g0(r6Var3.z()), x8.g0(r6Var4.z()), x8.g0(r6Var5.z()));
        if (r6Var3.z() > 1.610612736E9d && r6Var3.z() > (r6Var4.z() + r6Var5.z()) * 2) {
            r6Var3.l();
            m2.j("MicroMsg.FTS.PluginFTS", "try to delete old db and rebuild", null);
            ql3.f.INSTANCE.idkeyStat(729L, 14L, 1L, false);
        }
        try {
            d0 d0Var = this.f129224n;
            j1.i();
            d0Var.f129185f = new o(j1.u().h());
            d0.aa(this.f129224n);
            d0.da(this.f129224n);
            d0.fa(this.f129224n);
            d0.ga(this.f129224n);
            ((r10.k) ((s10.j) n0.c(s10.j.class))).da();
            ((o52.s) ((m00.l0) n0.c(m00.l0.class))).aa();
            if (((r10.k) ((s10.j) n0.c(s10.j.class))).f341375d) {
                ((r10.k) ((s10.j) n0.c(s10.j.class))).fa();
            }
        } catch (q e16) {
            throw e16;
        } catch (Exception e17) {
            if (d0.B) {
                return true;
            }
            m2.n("MicroMsg.FTS.PluginFTS", e17, "Index database corruption detected", new Object[0]);
            ((d0$$a) this.f129224n.f129190n).onCorruption(null);
        }
        return true;
    }
}
