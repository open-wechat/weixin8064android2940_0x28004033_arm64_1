package ji2;

import wq4.pl4;

/* loaded from: classes2.dex */
public final class p extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f280230d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(q qVar) {
        super(0);
        this.f280230d = qVar;
    }

    @Override // di5.a
    public Object invoke() {
        pl4 pl4Var = new pl4();
        q qVar = this.f280230d;
        pl4Var.set(2, Integer.valueOf(q.a(qVar, qVar.f280235c)));
        pl4Var.set(0, Integer.valueOf(q.a(qVar, qVar.f280236d)));
        pl4Var.set(1, Integer.valueOf(q.a(qVar, qVar.f280238f)));
        pl4Var.set(3, Integer.valueOf(q.a(qVar, qVar.f280237e)));
        return pl4Var;
    }
}
