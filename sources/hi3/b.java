package hi3;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import oh5.f0;

/* loaded from: classes6.dex */
public final class b extends vh5.l implements di5.l {

    /* renamed from: d */
    public int f261926d;

    /* renamed from: e */
    public final /* synthetic */ di5.a f261927e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(di5.a aVar, Continuation continuation) {
        super(1, continuation);
        this.f261927e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Continuation continuation) {
        return new b(this.f261927e, continuation);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        return ((b) create((Continuation) obj)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261926d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            k kVar = k.f261943a;
            this.f261926d = 1;
            obj = k.a(kVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        f0 f0Var = f0.f319900a;
        if (!zBooleanValue) {
            return f0Var;
        }
        this.f261927e.invoke();
        return f0Var;
    }
}
