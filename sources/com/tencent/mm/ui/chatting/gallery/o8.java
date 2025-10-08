package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class o8 implements hb0.s0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f189221d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w9 f189222e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189223f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f189224g;

    public o8(aw0.t2 t2Var, w9 w9Var, com.tencent.mm.storage.i8 i8Var, int i16) {
        this.f189221d = t2Var;
        this.f189222e = w9Var;
        this.f189223f = i8Var;
        this.f189224g = i16;
    }

    @Override // hb0.s0
    public void l(hb0.p0 p0Var) {
        if (p0Var != null) {
            aw0.t2 t2Var = this.f189221d;
            w9 w9Var = this.f189222e;
            com.tencent.mm.storage.i8 i8Var = this.f189223f;
            int i16 = this.f189224g;
            if (t2Var.d().equals(p0Var.f260401a)) {
                aw0.g3 g3Var = aw0.h3.f9767h;
                hb0.v0 v0Var = (hb0.v0) bv4.n0.c(hb0.v0.class);
                String str = p0Var.f260401a;
                ((gb0.i1) v0Var).getClass();
                aw0.t2 t2VarG = aw0.b3.g(str);
                aw0.h3 h3VarD = g3Var.d(t2VarG != null ? t2VarG.g() : null);
                if (h3VarD == null || h3VarD.f9771b) {
                    return;
                }
                ((gb0.g1) ((hb0.o0) bv4.n0.c(hb0.o0.class))).getClass();
                aw0.m2.ya().y(this);
                ((rd5.t0) rd5.t0.f344539d).B(new n8(w9Var, i8Var, i16));
            }
        }
    }
}
