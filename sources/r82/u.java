package r82;

import wq4.sq1;

/* loaded from: classes3.dex */
public final class u extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ o2 f343318d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f343319e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(o2 o2Var, di5.a aVar) {
        super(0);
        this.f343318d = o2Var;
        this.f343319e = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        sq1 sq1VarD3;
        o2 o2Var = this.f343318d;
        if (o2Var.e4().F3() && (sq1VarD3 = o2Var.e4().D3()) != null) {
            o2Var.S3(sq1VarD3, new z(o2Var));
        }
        this.f343319e.invoke();
        return oh5.f0.f319900a;
    }
}
