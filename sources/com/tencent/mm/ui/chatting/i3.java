package com.tencent.mm.ui.chatting;

/* loaded from: classes7.dex */
public class i3 implements hb0.s0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f189604d;

    /* renamed from: e, reason: collision with root package name */
    public final com.tencent.mm.storage.i8 f189605e;

    public i3(String str, com.tencent.mm.storage.i8 i8Var) {
        this.f189604d = str;
        this.f189605e = i8Var;
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        com.tencent.mm.storage.i8 i8Var;
        String str = p0Var.f260401a;
        ((gb0.i1) ((hb0.v0) bv4.n0.c(hb0.v0.class))).getClass();
        aw0.t2 t2VarG = aw0.b3.g(str);
        if (t2VarG == null || t2VarG.f9972i != 199 || (i8Var = this.f189605e) == null) {
            return;
        }
        j3.a(t2VarG, i8Var.I0(), this.f189604d, t2VarG.f9983t, t2VarG.f9976m, t2VarG.g(), i8Var.getType(), p53.k1.a(i8Var));
    }
}
