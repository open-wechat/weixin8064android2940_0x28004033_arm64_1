package sr2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes11.dex */
public final class d extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f358314d;

    public d(Continuation continuation) {
        super(2, continuation);
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new d(continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return new d((Continuation) obj2).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f358314d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.w wVar = b0.f358305h;
            if (wVar != null) {
                this.f358314d = 1;
                if (wVar.a(this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        b0.f358305h = null;
        return f0.f319900a;
    }
}
