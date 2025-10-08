package cj2;

import dz0.w6;

/* loaded from: classes2.dex */
public final class w0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i1 f24184d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w0(i1 i1Var) {
        super(0);
        this.f24184d = i1Var;
    }

    @Override // di5.a
    public Object invoke() {
        zi2.l lVarQd = ((w6) bv4.n0.c(w6.class)).Qd();
        StringBuilder sb6 = new StringBuilder("tab=");
        i1 i1Var = this.f24184d;
        sb6.append(i1Var.f24094a);
        ej2.b0 b0Var = new ej2.b0(lVarQd, sb6.toString());
        b0Var.f221748f.add(new v0(i1Var));
        return b0Var;
    }
}
