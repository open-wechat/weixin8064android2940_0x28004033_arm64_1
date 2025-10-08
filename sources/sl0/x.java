package sl0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f357187d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ f0 f357188e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ em0.f f357189f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(f0 f0Var, em0.f fVar, Continuation continuation) {
        super(2, continuation);
        this.f357188e = f0Var;
        this.f357189f = fVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f357188e, this.f357189f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357187d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vl0.i iVar = this.f357188e.f357097e;
            if (iVar != null) {
                this.f357187d = 1;
                if (iVar.o(this.f357189f, this) == aVar) {
                    return aVar;
                }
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
