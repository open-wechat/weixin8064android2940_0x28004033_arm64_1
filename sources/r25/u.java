package r25;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f341729d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f341730e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qb3.d f341731f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(h2 h2Var, qb3.d dVar, Continuation continuation) {
        super(2, continuation);
        this.f341730e = h2Var;
        this.f341731f = dVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new u(this.f341730e, this.f341731f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f341729d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f341729d = 1;
            if (this.f341730e.emit(this.f341731f, this) == aVar) {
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
