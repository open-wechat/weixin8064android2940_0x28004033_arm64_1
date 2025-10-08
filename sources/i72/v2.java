package i72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import zd2.d4;

/* loaded from: classes3.dex */
public final class v2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f267976d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ y2 f267977e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v2(y2 y2Var, Continuation continuation) {
        super(2, continuation);
        this.f267977e = y2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new v2(this.f267977e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((v2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f267976d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y2 y2Var = this.f267977e;
            kotlinx.coroutines.flow.i2 i2Var = ((d4) y2Var.business(d4.class)).M;
            u2 u2Var = new u2(y2Var);
            this.f267976d = 1;
            if (((kotlinx.coroutines.flow.g3) i2Var).a(u2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
