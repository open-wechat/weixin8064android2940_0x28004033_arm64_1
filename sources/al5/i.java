package al5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes10.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f4203d;

    /* renamed from: e */
    public final /* synthetic */ kotlinx.coroutines.flow.j f4204e;

    /* renamed from: f */
    public final /* synthetic */ q0 f4205f;

    /* renamed from: g */
    public final /* synthetic */ kotlinx.coroutines.sync.m f4206g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(kotlinx.coroutines.flow.j jVar, q0 q0Var, kotlinx.coroutines.sync.m mVar, Continuation continuation) {
        super(2, continuation);
        this.f4204e = jVar;
        this.f4205f = q0Var;
        this.f4206g = mVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f4204e, this.f4205f, this.f4206g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((i) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v0, types: [kotlinx.coroutines.sync.m] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v3, types: [kotlinx.coroutines.sync.o] */
    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4203d;
        ?? r26 = this.f4206g;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                kotlinx.coroutines.flow.j jVar = this.f4204e;
                q0 q0Var = this.f4205f;
                this.f4203d = 1;
                if (jVar.a(q0Var, this) == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            r26 = (kotlinx.coroutines.sync.o) r26;
            r26.b();
            return oh5.f0.f319900a;
        } catch (Throwable th6) {
            ((kotlinx.coroutines.sync.o) r26).b();
            throw th6;
        }
    }
}
