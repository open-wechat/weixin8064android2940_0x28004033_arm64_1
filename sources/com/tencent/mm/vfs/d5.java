package com.tencent.mm.vfs;

/* loaded from: classes10.dex */
public class d5 implements j65.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f199584d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g5 f199585e;

    public d5(g5 g5Var, boolean z16) {
        this.f199585e = g5Var;
        this.f199584d = z16;
    }

    @Override // j65.j
    public Object d(Object obj) {
        x1 x1Var = (x1) obj;
        if (this.f199584d && ".ref".equals(x1Var.f199918b)) {
            return null;
        }
        boolean z16 = x1Var.f199922f;
        g5 g5Var = this.f199585e;
        if (!z16) {
            if (x1Var.f199918b.charAt(r0.length() - 1) == '\u2316') {
                return g5Var.I(x1Var.f199917a.substring(0, r0.length() - 1), x1Var);
            }
        }
        g5Var.getClass();
        return new x1(g5Var, x1Var.f199917a, x1Var.f199918b, x1Var.f199919c, x1Var.f199920d, x1Var.f199921e, x1Var.f199922f);
    }
}
