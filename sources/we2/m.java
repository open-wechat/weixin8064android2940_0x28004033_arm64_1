package we2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.pr2;

/* loaded from: classes2.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f391361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ pr2 f391362e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(pr2 pr2Var, Continuation continuation) {
        super(2, continuation);
        this.f391362e = pr2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f391362e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f391361d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = l.f391354a;
            pr2 pr2Var = this.f391362e;
            this.f391361d = 1;
            obj = k.b(kVar, "MicroMsg.LongVideoMainFeedsDataFetchModel", pr2Var, null, 0L, null, this, 24, null);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
