package gk5;

import java.util.List;

/* loaded from: classes14.dex */
public final class l0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s0 f247988d;

    /* renamed from: e */
    public final /* synthetic */ boolean f247989e;

    /* renamed from: f */
    public final /* synthetic */ nj5.u0 f247990f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l0(s0 s0Var, boolean z16, nj5.u0 u0Var) {
        super(0);
        this.f247988d = s0Var;
        this.f247989e = z16;
        this.f247990f = u0Var;
    }

    @Override // di5.a
    public Object invoke() {
        List listQ0;
        s0 s0Var = this.f247988d;
        x0 x0VarA = s0Var.a(s0Var.f248038a.f248042c);
        if (x0VarA != null) {
            t tVar = s0Var.f248038a;
            boolean z16 = this.f247989e;
            nj5.u0 u0Var = this.f247990f;
            listQ0 = z16 ? ph5.n0.Q0(tVar.f248040a.f248012e.e(x0VarA, u0Var)) : ph5.n0.Q0(tVar.f248040a.f248012e.i(x0VarA, u0Var));
        } else {
            listQ0 = null;
        }
        return listQ0 == null ? ph5.p0.f327427d : listQ0;
    }
}
