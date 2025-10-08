package sl0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes13.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f357167d;

    /* renamed from: e */
    public final /* synthetic */ q f357168e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(q qVar, Continuation continuation) {
        super(2, continuation);
        this.f357168e = qVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new o(this.f357168e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f357167d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            vl0.i iVar = this.f357168e.f357097e;
            if (iVar != null) {
                this.f357167d = 1;
                if (iVar.i(this) == aVar) {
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
