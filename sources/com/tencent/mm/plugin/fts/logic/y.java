package com.tencent.mm.plugin.fts.logic;

/* loaded from: classes9.dex */
public class y extends fs2.c {

    /* renamed from: n */
    public final String f129504n;

    /* renamed from: o */
    public boolean f129505o = false;

    /* renamed from: p */
    public final /* synthetic */ v0 f129506p;

    public y(v0 v0Var, String str) {
        this.f129506p = v0Var;
        this.f129504n = str;
    }

    @Override // fs2.c
    public String getName() {
        return "InsertContactTask";
    }

    @Override // fs2.c
    public boolean i() {
        String str = this.f129504n;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FTS.FTS5SearchContactLogic", "Insert Contact %s", str);
        v0 v0Var = this.f129506p;
        com.tencent.mm.storage.d3 d3VarA = ((com.tencent.mm.plugin.fts.p) v0Var.f129463h).a(str);
        if (d3VarA.h1().length() <= 0 || !v0Var.n(d3VarA)) {
            this.f129505o = true;
        } else {
            v0Var.k(d3VarA);
        }
        v0Var.f129465m.remove(str);
        v0Var.f129464i.remove(str);
        return true;
    }

    @Override // fs2.c
    public String j() {
        return String.format("{username: %s isSkipped: %b}", this.f129504n, Boolean.valueOf(this.f129505o));
    }
}
