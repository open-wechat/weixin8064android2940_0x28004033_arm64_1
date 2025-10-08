package o52;

import b32.s1;
import bv4.n0;
import com.tencent.mm.plugin.finder.service.t1;
import com.tencent.mm.plugin.fts.d0;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import es2.y;
import es2.z;
import ht4.o0;
import pp2.f5;
import pp2.i5;

/* loaded from: classes9.dex */
public class k extends es2.b {

    /* renamed from: e */
    public y f316643e;

    /* renamed from: f */
    public e f316644f;

    /* renamed from: g */
    public fs2.c f316645g = null;

    /* renamed from: h */
    public final o0 f316646h = new f(this);

    public static s1 j(k kVar, String username) {
        kVar.getClass();
        w6 w6Var = (w6) ((f5) n0.c(f5.class));
        w6Var.getClass();
        kotlin.jvm.internal.o.g(username, "username");
        s1 s1VarX0 = w6Var.yc().x0(username);
        Object[] objArr = new Object[2];
        objArr[0] = username;
        objArr[1] = s1VarX0 != null ? s1VarX0.R0() : "null";
        m2.j("MicroMsg.FTS.FTS5SearchFinderFollowerLogic", "getContactFromDB, contact %s %s", objArr);
        return s1VarX0;
    }

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        i iVar = new i(this, tVar);
        ((com.tencent.mm.plugin.fts.t) this.f316643e).b(-65536, iVar);
        return iVar;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchFinderFollowerLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((d0) ((z) n0.c(z.class))).Ra()) {
            m2.j("MicroMsg.FTS.FTS5SearchFinderFollowerLogic", "Create Fail!", null);
            return false;
        }
        m2.j("MicroMsg.FTS.FTS5SearchFinderFollowerLogic", "Create Success!", null);
        this.f316644f = (e) ((d0) ((z) n0.c(z.class))).Ka(1792);
        com.tencent.mm.plugin.fts.t tVar = ((d0) ((z) n0.c(z.class))).f129183d;
        this.f316643e = tVar;
        tVar.b(65646, new j(this));
        ((t1) ((i5) n0.c(i5.class))).aa(this.f316646h);
        return true;
    }

    @Override // es2.b
    public boolean i() {
        ((t1) ((i5) n0.c(i5.class))).hb(this.f316646h);
        this.f316644f = null;
        this.f316643e = null;
        return true;
    }
}
