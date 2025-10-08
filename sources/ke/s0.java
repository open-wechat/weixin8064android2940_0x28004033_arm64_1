package ke;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class s0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f288687d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f288688e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u0 f288689f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f288690g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s0(u0 u0Var, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f288689f = u0Var;
        this.f288690g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s0 s0Var = new s0(this.f288689f, this.f288690g, continuation);
        s0Var.f288688e = obj;
        return s0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288687d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            th5.l f7257e = ((kotlinx.coroutines.x0) this.f288688e).getF7257e();
            r0 r0Var = new r0(this.f288689f, this.f288690g, null);
            this.f288687d = 1;
            if (kotlinx.coroutines.l.g(f7257e, r0Var, this) == aVar) {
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
