package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class f extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324738d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ l f324739e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ jo1 f324740f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qb2.g f324741g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(l lVar, jo1 jo1Var, qb2.g gVar, Continuation continuation) {
        super(2, continuation);
        this.f324739e = lVar;
        this.f324740f = jo1Var;
        this.f324741g = gVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f(this.f324739e, this.f324740f, this.f324741g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324738d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f324738d = 1;
            if (kotlinx.coroutines.j1.b(1250L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        l.c(this.f324739e, this.f324740f.getString(0), 1, this.f324741g.f334374b);
        l.e(this.f324739e, this.f324740f.getString(0), this.f324741g.f334374b, 1);
        return oh5.f0.f319900a;
    }
}
