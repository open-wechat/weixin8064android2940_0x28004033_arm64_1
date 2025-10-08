package xf1;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import rt.b0;
import vh5.l;

/* loaded from: classes13.dex */
public final class a extends l implements p {

    /* renamed from: d */
    public int f422969d;

    /* renamed from: e */
    public /* synthetic */ Object f422970e;

    /* renamed from: f */
    public final /* synthetic */ e f422971f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(e eVar, Continuation continuation) {
        super(2, continuation);
        this.f422971f = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a aVar = new a(this.f422971f, continuation);
        aVar.f422970e = obj;
        return aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f422969d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ((x0) this.f422970e).hashCode();
            e eVar = this.f422971f;
            String str = eVar.f422977e;
            b0 b0Var = eVar.f422982m;
            String str2 = eVar.f422980h;
            float f16 = eVar.f422978f;
            this.f422969d = 1;
            if (((wf1.p) b0Var).Pa(str, str2, f16, this) == aVar) {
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
