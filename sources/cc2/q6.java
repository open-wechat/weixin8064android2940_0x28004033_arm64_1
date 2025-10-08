package cc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class q6 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f22586d;

    /* renamed from: e */
    public final /* synthetic */ p8 f22587e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q6(p8 p8Var, Continuation continuation) {
        super(2, continuation);
        this.f22587e = p8Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new q6(this.f22587e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((q6) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f22586d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f22586d = 1;
            obj = u6.b(this.f22587e, this);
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
