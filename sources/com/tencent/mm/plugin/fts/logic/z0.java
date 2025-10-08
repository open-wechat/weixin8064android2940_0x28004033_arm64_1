package com.tencent.mm.plugin.fts.logic;

import com.tencent.mm.autogen.events.UpdateLanguageEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.r6;
import com.tencent.mm.vfs.r7;
import com.tencent.mm.vfs.w6;

/* loaded from: classes9.dex */
public class z0 extends es2.b {

    /* renamed from: e */
    public es2.y f129516e;

    /* renamed from: f */
    public es2.y f129517f;

    /* renamed from: g */
    public ls2.d f129518g;

    /* renamed from: h */
    public final IListener f129519h;

    /* renamed from: i */
    public final IListener f129520i;

    public z0() {
        com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f129519h = new IListener<UpdateLanguageEvent>(b0Var) { // from class: com.tencent.mm.plugin.fts.logic.FTS5SearchFeatureLogic$1
            public FTS5SearchFeatureLogic$1(androidx.lifecycle.y b0Var2) {
                super(b0Var2);
                this.__eventId = -1874260055;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                z0 z0Var = this.f129239d;
                ((com.tencent.mm.plugin.fts.t) z0Var.f129516e).b(65596, new x0(z0Var, true));
                return true;
            }
        };
        this.f129520i = new FTS5SearchFeatureLogic$2(this, b0Var2);
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0127 A[PHI: r10
  0x0127: PHI (r10v3 fs2.f) = 
  (r10v2 fs2.f)
  (r10v2 fs2.f)
  (r10v2 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
  (r10v5 fs2.f)
 binds: [B:103:0x007b, B:106:0x0087, B:109:0x0091, B:116:0x00d2, B:144:0x0140, B:141:0x0131, B:136:0x0122, B:137:0x0124, B:134:0x0119, B:129:0x0102, B:126:0x00f7, B:123:0x00ec, B:120:0x00dd] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static java.util.List j(com.tencent.mm.plugin.fts.logic.z0 r16, java.lang.String r17) throws fs2.y {
        /*
            Method dump skipped, instructions count: 447
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.logic.z0.j(com.tencent.mm.plugin.fts.logic.z0, java.lang.String):java.util.List");
    }

    public static r6 k() {
        r6 r6Var = new r6(new r6(vj0.b.h(), "fts"), "feature");
        if (!r6Var.m()) {
            r6Var.H();
        }
        r6 r6Var2 = new r6(r6Var, "fts_feature");
        if (!r6Var2.m()) {
            r6Var2.H();
        }
        return r6Var2;
    }

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        y0 y0Var = new y0(this, tVar, null);
        ((com.tencent.mm.plugin.fts.t) this.f129517f).b(-65536, y0Var);
        return y0Var;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchFeatureLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchFeatureLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchFeatureLogic", "Create Success!", null);
        this.f129516e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        this.f129517f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129184e;
        this.f129518g = (ls2.d) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(17);
        this.f129519h.alive();
        this.f129520i.alive();
        ((com.tencent.mm.plugin.fts.t) this.f129516e).b(131132, new x0(this, false));
        return true;
    }

    @Override // es2.b
    public boolean i() {
        this.f129519h.dead();
        this.f129520i.dead();
        this.f129518g = null;
        this.f129516e = null;
        this.f129517f = null;
        return true;
    }

    public final int l(r6 r6Var) throws NumberFormatException {
        r6 r6Var2 = new r6(r6Var, "version.info");
        int i16 = 0;
        int i17 = -1;
        try {
            if (r6Var2.m()) {
                i16 = Integer.parseInt(w6.N(r6Var2.o()), 10);
                i17 = i16;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchFeatureLogic", "version file %s not exist", r6Var2.o());
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchFeatureLogic", e16, "getFeatureVersion", new Object[i16]);
        }
        return i17;
    }

    public final boolean m(String str) throws Throwable {
        r7 r7Var = q7.f199827a;
        r6 r6VarI0 = vj0.b.i0("fts/feature/temp");
        w6.f(r6VarI0.o());
        w6.v(r6VarI0.o());
        try {
            int iR = w6.R(str, r6VarI0.o());
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchFeatureLogic", "unzip %s %d", str, Integer.valueOf(iR));
            if (iR >= 0) {
                r6 r6VarK = k();
                r6 r6Var = new r6(r6VarI0, "fts_feature");
                int iL = l(r6Var);
                int iL2 = l(r6VarK);
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchFeatureLogic", "updateFeatureList: updateVersion %d currentVersion %d", Integer.valueOf(iL), Integer.valueOf(iL2));
                if (iL > iL2) {
                    w6.f(r6VarK.o());
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchFeatureLogic", "updateFeatureList rename ret=%b, currentVersion=%s", Boolean.valueOf(r6Var.I(r6VarK)), Integer.valueOf(l(r6VarK)));
                    return true;
                }
            }
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.FTS.FTS5SearchFeatureLogic", e16, "updateFeatureList", new Object[0]);
        }
        return false;
    }
}
