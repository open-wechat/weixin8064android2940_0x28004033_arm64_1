package pp0;

import di5.p;
import iq0.r;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class j extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f329364d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o f329365e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(o oVar, Continuation continuation) {
        super(2, continuation);
        this.f329365e = oVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f329365e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f329364d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            r rVarO4 = this.f329365e.o4();
            this.f329364d = 1;
            if (r.o(rVarO4, null, this, 1, null) == aVar) {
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
