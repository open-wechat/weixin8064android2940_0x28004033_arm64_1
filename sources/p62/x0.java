package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.be;
import wq4.lg1;

/* loaded from: classes3.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325210d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f325211e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ be f325212f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(p1 p1Var, be beVar, Continuation continuation) {
        super(2, continuation);
        this.f325211e = p1Var;
        this.f325212f = beVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f325211e, this.f325212f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325210d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var = this.f325211e;
            be beVar = this.f325212f;
            Integer num = new Integer(beVar.f334206a.getInteger(0));
            lg1 lg1VarG = qb2.q.g(beVar.f334206a);
            this.f325210d = 1;
            if (p1.t(p1Var, 2, num, lg1VarG, 0, this, 8, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
