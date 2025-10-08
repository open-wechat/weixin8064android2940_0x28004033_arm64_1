package j52;

import wq4.f51;

/* loaded from: classes.dex */
public final class y extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v1 f277304d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public y(v1 v1Var) {
        super(0);
        this.f277304d = v1Var;
    }

    @Override // di5.a
    public Object invoke() {
        f51 f51Var = new f51();
        v1 v1Var = this.f277304d;
        f51Var.set(5, Long.valueOf(v1Var.f277248J));
        f51Var.set(4, v1Var.I);
        f51Var.set(3, Long.valueOf(v1Var.F));
        f51Var.set(6, Long.valueOf(v1Var.K));
        return new oh5.l(f51Var, v1Var.E);
    }
}
