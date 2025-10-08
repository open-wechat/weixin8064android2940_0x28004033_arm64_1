package androidx.paging.compose;

import di5.p;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import kotlinx.coroutines.x0;
import oh5.f0;
import vh5.l;

/* loaded from: classes12.dex */
public final class g extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public int f7397d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e f7398e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(e eVar, Continuation continuation) {
        super(2, continuation);
        this.f7398e = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f7398e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f7397d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f7397d = 1;
            e eVar = this.f7398e;
            Object objA = ((g3) eVar.f7393c.f441721i).a(new a(eVar), this);
            if (objA != aVar) {
                objA = f0Var;
            }
            if (objA == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
