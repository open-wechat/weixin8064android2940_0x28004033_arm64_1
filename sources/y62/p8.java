package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sf1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class p8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f431465d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b9 f431466e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ su1 f431467f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(b9 b9Var, su1 su1Var, Continuation continuation) {
        super(2, continuation);
        this.f431466e = b9Var;
        this.f431467f = su1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p8(this.f431466e, this.f431467f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f431465d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f431465d = 1;
            if (kotlinx.coroutines.j1.b(800L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        b9 b9Var = this.f431466e;
        ((zd2.v0) b9Var.business(zd2.v0.class)).N3().a(new qb2.be(this.f431467f, 0, 0, 0, false, 24, null), true);
        d72.b.M3(b9Var, aj0.b.f3763h2, null, 2, null);
        long j16 = ((zd2.x0) b9Var.business(zd2.x0.class)).f444317q.getLong(0);
        byte[] bArr = ((zd2.x0) b9Var.business(zd2.x0.class)).f444314n;
        String strE = np2.c.e(b9Var.B3());
        long j17 = ((zd2.x0) b9Var.business(zd2.x0.class)).f444313m;
        sf1 sf1VarF = ((zd2.v0) b9Var.business(zd2.v0.class)).N3().f();
        new rb2.d1(j16, bArr, strE, j17, sf1VarF, 3, new jd2.a(j16, bArr, strE, j17, sf1VarF)).j();
        return oh5.f0.f319900a;
    }
}
