package a31;

import bv4.n0;
import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import es2.y;
import es2.z;
import fs2.t;
import ht4.o0;
import java.util.concurrent.ConcurrentSkipListSet;
import xr.w1;
import yr.x3;

/* loaded from: classes9.dex */
public class g extends es2.b {

    /* renamed from: e */
    public y f880e;

    /* renamed from: f */
    public h f881f;

    /* renamed from: g */
    public final o0 f882g = new b(this);

    @Override // es2.w
    public fs2.c b(t tVar) {
        e eVar = new e(this, tVar);
        ((com.tencent.mm.plugin.fts.t) this.f880e).b(-65536, eVar);
        return eVar;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchWeAppLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((d0) ((z) n0.c(z.class))).Ra()) {
            m2.j("MicroMsg.FTS.FTS5SearchWeAppLogic", "Create Fail!", null);
            return false;
        }
        m2.j("MicroMsg.FTS.FTS5SearchWeAppLogic", "Create Success!", null);
        this.f881f = (h) ((d0) ((z) n0.c(z.class))).Ka(512);
        com.tencent.mm.plugin.fts.t tVar = ((d0) ((z) n0.c(z.class))).f129183d;
        this.f880e = tVar;
        tVar.b(65616, new f(this));
        x3 x3Var = (x3) n0.c(x3.class);
        o0 o0Var = this.f882g;
        w1 w1Var = (w1) x3Var;
        boolean z16 = w1Var.f427180d.get();
        ConcurrentSkipListSet concurrentSkipListSet = w1Var.f427181e;
        if (!z16) {
            concurrentSkipListSet.add(o0Var);
            return true;
        }
        while (!concurrentSkipListSet.isEmpty()) {
            o0 o0Var2 = (o0) concurrentSkipListSet.pollFirst();
            if (o0Var2 != null && h9.Na() != null) {
                h9.Na().add(o0Var2);
            }
        }
        if (h9.Na() == null) {
            return true;
        }
        h9.Na().add(o0Var);
        return true;
    }

    @Override // es2.b
    public boolean i() {
        x3 x3Var = (x3) n0.c(x3.class);
        o0 o0Var = this.f882g;
        ConcurrentSkipListSet concurrentSkipListSet = ((w1) x3Var).f427181e;
        try {
            if (h9.Na() != null) {
                h9.Na().remove(o0Var);
            }
        } catch (nt0.c unused) {
        } catch (Throwable th6) {
            concurrentSkipListSet.remove(o0Var);
            throw th6;
        }
        concurrentSkipListSet.remove(o0Var);
        this.f881f = null;
        this.f880e = null;
        return true;
    }
}
