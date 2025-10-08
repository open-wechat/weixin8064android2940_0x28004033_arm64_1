package p62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.lg1;
import wq4.su1;

/* loaded from: classes3.dex */
public final class i1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f324822d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ p1 f324823e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f324824f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i1(p1 p1Var, int i16, Continuation continuation) {
        super(2, continuation);
        this.f324823e = p1Var;
        this.f324824f = i16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i1(this.f324823e, this.f324824f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f324822d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p1 p1Var = this.f324823e;
            su1 su1Var = p1Var.f325037m;
            Integer num = su1Var != null ? new Integer(su1Var.getInteger(0)) : null;
            su1 su1Var2 = this.f324823e.f325037m;
            lg1 lg1VarG = su1Var2 != null ? qb2.q.g(su1Var2) : null;
            int i17 = this.f324824f;
            this.f324822d = 1;
            if (p1Var.s(4, num, lg1VarG, i17, this) == aVar) {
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
