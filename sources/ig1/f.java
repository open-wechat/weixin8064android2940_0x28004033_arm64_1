package ig1;

import bv4.n0;
import c30.i;
import com.tencent.mm.feature.emoji.b0;
import com.tencent.mm.modelimage.c2;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.pluginsdk.model.app.g0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.r4;
import cs.q0;
import d30.c0;
import gb0.g1;
import hb0.o0;
import nt0.n8;
import qd3.p;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public class f extends zf1.a {

    /* renamed from: d */
    public static f f269907d;

    /* renamed from: b */
    public d f269908b;

    /* renamed from: c */
    public c f269909c;

    public static f f() {
        if (f269907d == null) {
            f fVar = new f();
            f269907d = fVar;
            zf1.a.a(fVar);
        }
        return f269907d;
    }

    @Override // zf1.a
    public void b() {
        Object[] objArr = new Object[1];
        d dVar = this.f269908b;
        objArr[0] = Integer.valueOf(dVar != null ? dVar.f269902o : -1);
        m2.o("MicroMsg.BackupStorageModel", "releaseBackupModel: uin=%s", objArr);
        f269907d = null;
    }

    public void c() {
        if (e().f269902o != 0) {
            m2.s("MicroMsg.BackupStorageModel", "[backupInitStorage] backupStorage has already initialized", null);
            return;
        }
        j1.i();
        String strE = j1.u().e();
        int iD = n8.b().D();
        m2.j("MicroMsg.BackupStorageModel", "[backupInitStorage] accountPath=%s, uin=%d", strE, Integer.valueOf(iD));
        d dVarE = e();
        dVarE.getClass();
        Integer numValueOf = Integer.valueOf(iD);
        boolean z16 = x8.f182599a;
        m2.j("MicroMsg.BackupStorage", "setBackupStorage, accPath:%s, accUin:%d, caller:%s", strE, numValueOf, new c4());
        dVarE.f269902o = iD;
        dVarE.f269903p = strE;
        dVarE.f269901n = n8.b().t();
        dVarE.f269888a = n8.b().q();
        dVarE.f269889b = n8.b().r();
        dVarE.f269891d = n8.b().s();
        dVarE.f269890c = n8.b().v();
        dVarE.f269894g = n8.b().z();
        ((i) ((c0) n0.c(c0.class))).getClass();
        dVarE.f269892e = c2.ya();
        ((b0) n0.c(b0.class)).getClass();
        dVarE.f269893f = r4.f().c();
        dVarE.f269896i = ((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a();
        ((g1) ((o0) n0.c(o0.class))).getClass();
        dVarE.f269895h = aw0.m2.ya();
        dVarE.f269897j = (g0) ((q0) ((ds.q0) n0.c(ds.q0.class))).da();
        ((q0) ((ds.q0) n0.c(ds.q0.class))).getClass();
        dVarE.f269898k = p.sa();
        dVarE.f269899l = (com.tencent.mm.pluginsdk.model.app.e) ((q0) ((ds.q0) n0.c(ds.q0.class))).aa();
        n8.b().getClass();
        j1.i();
        j1.b().c();
        dVarE.f269900m = ((u1) ((i3) j1.s(i3.class))).ma();
    }

    public c d() {
        if (this.f269909c == null) {
            this.f269909c = new c();
        }
        return this.f269909c;
    }

    public d e() {
        if (this.f269908b == null) {
            this.f269908b = new d();
        }
        return this.f269908b;
    }
}
