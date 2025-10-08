package xf1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rt.b0;
import vh5.l;

/* loaded from: classes13.dex */
public final class b extends l implements p {

    /* renamed from: d */
    public int f422972d;

    /* renamed from: e */
    public final /* synthetic */ e f422973e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(e eVar, Continuation continuation) {
        super(2, continuation);
        this.f422973e = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b(this.f422973e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f422972d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            e eVar = this.f422973e;
            b0 b0Var = eVar.f422982m;
            String str = eVar.f422977e;
            String str2 = eVar.f422980h;
            float f16 = eVar.f422978f;
            this.f422972d = 1;
            if (b0.If(b0Var, str, str2, f16, null, this, 8, null) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0.f319900a;
    }
}
