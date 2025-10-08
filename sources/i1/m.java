package i1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import v0.i0;
import v0.u2;

/* loaded from: classes12.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f266134d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r f266135e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(r rVar, Continuation continuation) {
        super(2, continuation);
        this.f266135e = rVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f266135e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f266134d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            v0.d dVar = this.f266135e.f266151h;
            Float f16 = new Float(1.0f);
            u2 u2VarD = v0.p.d(225, 0, i0.f377475a, 2, null);
            this.f266134d = 1;
            if (v0.d.b(dVar, f16, u2VarD, null, null, this, 12, null) == aVar) {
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
