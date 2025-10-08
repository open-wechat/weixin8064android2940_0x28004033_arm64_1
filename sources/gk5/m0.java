package gk5;

import java.util.List;

/* loaded from: classes14.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ s0 f247994d;

    /* renamed from: e */
    public final /* synthetic */ uj5.h0 f247995e;

    /* renamed from: f */
    public final /* synthetic */ c f247996f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(s0 s0Var, uj5.h0 h0Var, c cVar) {
        super(0);
        this.f247994d = s0Var;
        this.f247995e = h0Var;
        this.f247996f = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        s0 s0Var = this.f247994d;
        x0 x0VarA = s0Var.a(s0Var.f248038a.f248042c);
        List listD = x0VarA != null ? s0Var.f248038a.f248040a.f248012e.d(x0VarA, this.f247995e, this.f247996f) : null;
        return listD == null ? ph5.p0.f327427d : listD;
    }
}
