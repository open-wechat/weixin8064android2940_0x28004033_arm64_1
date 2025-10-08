package b45;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class x extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f12454d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.flow.j f12455e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(kotlinx.coroutines.flow.j jVar, Continuation continuation) {
        super(2, continuation);
        this.f12455e = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x(this.f12455e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f12454d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            w wVar = w.f12419d;
            this.f12454d = 1;
            if (this.f12455e.a(wVar, this) == aVar) {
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
