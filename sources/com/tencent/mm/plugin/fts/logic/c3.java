package com.tencent.mm.plugin.fts.logic;

import java.util.HashMap;
import java.util.HashSet;

/* loaded from: classes9.dex */
public class c3 extends es2.b {

    /* renamed from: e */
    public es2.y f129276e;

    /* renamed from: f */
    public es2.y f129277f;

    /* renamed from: g */
    public ls2.i f129278g;

    /* renamed from: h */
    public HashSet f129279h;

    @Override // es2.w
    public fs2.c b(fs2.t tVar) {
        a3 a3Var = new a3(this, tVar);
        ((com.tencent.mm.plugin.fts.t) this.f129277f).b(-65536, a3Var);
        return a3Var;
    }

    @Override // es2.b, es2.w
    public void d(String str, fs2.w wVar, int i16, HashMap map) {
        b3 b3Var = new b3(this, null);
        b3Var.f129262n = str;
        b3Var.f129263o = wVar;
        b3Var.f129264p = i16;
        b3Var.f129265q = map;
        ((com.tencent.mm.plugin.fts.t) this.f129276e).b(65626, b3Var);
    }

    @Override // es2.w
    public String getName() {
        return "FTS5SearchTopHitsLogic";
    }

    @Override // es2.b
    public boolean h() {
        if (!((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ra()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchTopHitsLogic", "Create Fail!", null);
            return false;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchTopHitsLogic", "Create Success!", null);
        this.f129279h = new HashSet();
        this.f129278g = (ls2.i) ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).Ka(1);
        this.f129276e = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129183d;
        this.f129277f = ((com.tencent.mm.plugin.fts.d0) ((es2.z) bv4.n0.c(es2.z.class))).f129184e;
        ((com.tencent.mm.plugin.fts.t) this.f129276e).b(65626, new z2(this, null));
        return true;
    }

    @Override // es2.b
    public boolean i() {
        HashSet hashSet = this.f129279h;
        if (hashSet != null) {
            hashSet.clear();
        }
        this.f129278g = null;
        this.f129276e = null;
        this.f129277f = null;
        return true;
    }

    public void j(String str) {
        if (this.f129279h.add(str)) {
            ls2.i iVar = this.f129278g;
            iVar.f300254t.bindLong(1, 1L);
            iVar.f300254t.bindString(2, str);
            iVar.f300254t.execute();
        }
    }
}
