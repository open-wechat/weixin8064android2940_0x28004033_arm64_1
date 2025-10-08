package e35;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f218311d;

    /* renamed from: e */
    public final /* synthetic */ b f218312e;

    /* renamed from: f */
    public final /* synthetic */ fs2.u f218313f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, fs2.u uVar, Continuation continuation) {
        super(2, continuation);
        this.f218312e = bVar;
        this.f218313f = uVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f218312e, this.f218313f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f218311d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            h2 h2Var = this.f218312e.f218314d;
            this.f218311d = 1;
            if (h2Var.emit(this.f218313f, this) == aVar) {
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
