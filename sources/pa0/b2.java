package pa0;

import gf5.vz;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f325921d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ vz f325922e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(vz vzVar, Continuation continuation) {
        super(2, continuation);
        this.f325922e = vzVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f325922e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f325921d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a2 a2Var = new a2(this.f325922e, null);
            this.f325921d = 1;
            obj = kotlinx.coroutines.y3.c(1000L, a2Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        Boolean bool = (Boolean) obj;
        return Boolean.valueOf(bool != null ? bool.booleanValue() : false);
    }
}
