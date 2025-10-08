package ol2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import oh5.f0;

/* loaded from: classes7.dex */
public final class a extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f320447d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f320448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b f320449f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(b bVar, Continuation continuation) {
        super(2, continuation);
        this.f320449f = bVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a aVar = new a(this.f320449f, continuation);
        aVar.f320448e = obj;
        return aVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f320447d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (x0) this.f320448e;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (x0) this.f320448e;
            ResultKt.throwOnFailure(obj);
        }
        while (y0.h(x0Var)) {
            this.f320449f.c();
            long j16 = r3.f320458i * 1000;
            this.f320448e = x0Var;
            this.f320447d = 1;
            if (j1.b(j16, this) == aVar) {
                return aVar;
            }
        }
        return f0.f319900a;
    }
}
