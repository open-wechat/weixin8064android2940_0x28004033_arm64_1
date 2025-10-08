package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import qb2.be;
import wq4.lg1;

/* loaded from: classes3.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324608d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f324609e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f324610f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ be f324611g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(p1 p1Var, boolean z16, be beVar, Continuation continuation) {
        super(2, continuation);
        this.f324609e = p1Var;
        this.f324610f = z16;
        this.f324611g = beVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f324609e, this.f324610f, this.f324611g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324608d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var = this.f324609e;
            int i17 = this.f324610f ? 3 : 1;
            be beVar = this.f324611g;
            Integer num = new Integer(beVar.f334206a.getInteger(0));
            lg1 lg1VarG = qb2.q.g(beVar.f334206a);
            this.f324608d = 1;
            if (p1.t(p1Var, i17, num, lg1VarG, 0, this, 8, null) == aVar) {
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
