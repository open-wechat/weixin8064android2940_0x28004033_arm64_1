package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.j91;

/* loaded from: classes3.dex */
public final class w8 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f432055d;

    /* renamed from: e */
    public final /* synthetic */ b9 f432056e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w8(b9 b9Var, Continuation continuation) {
        super(2, continuation);
        this.f432056e = b9Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new w8(this.f432056e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((w8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f432055d;
        b9 b9Var = this.f432056e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            j91 j91Var = b9Var.f430284n;
            int integer = j91Var != null ? j91Var.getInteger(5) : 12;
            this.f432055d = 1;
            if (kotlinx.coroutines.j1.b(integer * 1000, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        b9.S3(b9Var, false, null, 2, null);
        return oh5.f0.f319900a;
    }
}
