package com.tencent.mm.plugin.fts.logic;

import java.util.HashSet;
import java.util.List;

/* loaded from: classes9.dex */
public final class k extends es2.b {

    /* renamed from: e */
    public es2.y f129340e;

    /* renamed from: f */
    public es2.y f129341f;

    /* renamed from: g */
    public ls2.a f129342g;

    /* renamed from: h */
    public final int f129343h = 131093;

    /* renamed from: i */
    public final HashSet f129344i = new HashSet();

    /* renamed from: m */
    public final ht4.o0 f129345m = new j(this);

    public static final void j(k kVar, com.tencent.mm.storage.e2 e2Var) {
        long jB;
        es2.v vVarMa;
        kVar.getClass();
        List listJ0 = e2Var.J0();
        kotlin.jvm.internal.o.f(listJ0, "getMemberList(...)");
        String strE0 = ph5.n0.e0(listJ0, "\u200b", null, null, 0, null, null, 62, null);
        es2.z zVar = (es2.z) bv4.n0.c(es2.z.class);
        if (zVar == null || (vVarMa = ((com.tencent.mm.plugin.fts.d0) zVar).Ma()) == null) {
            jB = 0;
        } else {
            String str = e2Var.field_chatroomname;
            if (str == null) {
                str = "";
            }
            jB = ((com.tencent.mm.plugin.fts.p) vVarMa).b(str);
        }
        long j16 = jB;
        ls2.a aVar = kVar.f129342g;
        if (aVar != null) {
            long size = e2Var.J0().size();
            String str2 = e2Var.field_chatroomname;
            aVar.s(2097168, 54, size, str2 == null ? "" : str2, j16, strE0);
        }
    }

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        es2.y yVar = this.f129341f;
        if (tVar == null || yVar == null) {
            kotlin.jvm.internal.o.f(null, "search(...)");
            throw null;
        }
        int i16 = tVar.f233110b;
        if (i16 == 8) {
            g gVar = new g(this, tVar);
            ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, gVar);
            return gVar;
        }
        if (i16 == 13) {
            h hVar = new h(this, tVar);
            ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, hVar);
            return hVar;
        }
        if (i16 != 15) {
            kotlin.jvm.internal.o.d(null);
            throw null;
        }
        i iVar = new i(this, tVar);
        ((com.tencent.mm.plugin.fts.t) yVar).b(-65536, iVar);
        return iVar;
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchChatroomMemberLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchChatroomMemberLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchChatroomMemberLogic", "Create Success!", null);
        this.f129340e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        this.f129341f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129184e;
        es2.u uVarKa = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(5);
        this.f129342g = uVarKa instanceof ls2.a ? (ls2.a) uVarKa : null;
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().add(this.f129345m);
        es2.y yVar = this.f129340e;
        if (yVar == null) {
            return true;
        }
        ((com.tencent.mm.plugin.fts.t) yVar).b(this.f129343h, new e(this));
        return true;
    }

    @Override // es2.b
    public boolean i() {
        ((zn1.a) ((ao1.f) rg0.j1.s(ao1.f.class))).a().remove(this.f129345m);
        this.f129342g = null;
        this.f129340e = null;
        this.f129341f = null;
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x002b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean k(com.tencent.mm.storage.e2 r6) {
        /*
            r5 = this;
            java.lang.String r0 = "chatroomMember"
            kotlin.jvm.internal.o.g(r6, r0)
            java.lang.String r0 = nt0.w1.s()
            int r1 = r6.field_chatroomStatus
            ht4.e0 r2 = com.tencent.mm.storage.e2.V1
            long r1 = (long) r1
            r3 = 2
            long r1 = r1 & r3
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            r2 = 1
            r3 = 0
            if (r1 != 0) goto L19
            r1 = r2
            goto L1a
        L19:
            r1 = r3
        L1a:
            if (r1 != 0) goto L3b
            java.lang.String r1 = r6.field_memberlist
            if (r1 == 0) goto L2b
            kotlin.jvm.internal.o.d(r0)
            boolean r0 = wk5.n0.y(r1, r0, r3)
            if (r0 != r2) goto L2b
            r0 = r2
            goto L2c
        L2b:
            r0 = r3
        L2c:
            if (r0 == 0) goto L3b
            java.util.List r6 = r6.J0()
            int r6 = r6.size()
            r0 = 3
            if (r6 >= r0) goto L3a
            goto L3b
        L3a:
            r2 = r3
        L3b:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.fts.logic.k.k(com.tencent.mm.storage.e2):boolean");
    }
}
