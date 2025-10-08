package cf1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;

/* loaded from: classes3.dex */
public final class m extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f23338d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.a f23339e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f23339e = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m(this.f23339e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f23338d;
        if (i16 != 0 && i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        while (!o.f23346f) {
            this.f23338d = 1;
            if (j1.b(50L, this) == aVar) {
                return aVar;
            }
        }
        di5.a aVar2 = this.f23339e;
        if (aVar2 != null) {
            aVar2.invoke();
        }
        return oh5.f0.f319900a;
    }
}
