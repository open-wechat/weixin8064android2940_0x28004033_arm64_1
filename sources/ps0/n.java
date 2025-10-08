package ps0;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import wq4.re3;

/* loaded from: classes6.dex */
public final class n extends vh5.l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f330476d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ oh5.l f330477e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(oh5.l lVar, Continuation continuation) {
        super(2, continuation);
        this.f330477e = lVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n(this.f330477e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((n) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330476d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            ys0.d dVar = ys0.d.f439102a;
            String str = (String) this.f330477e.f319907d;
            this.f330476d = 1;
            obj = dVar.c(str, 4, false, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        re3 re3Var = (re3) obj;
        if (re3Var != null) {
            return re3Var.f408988d;
        }
        return null;
    }
}
