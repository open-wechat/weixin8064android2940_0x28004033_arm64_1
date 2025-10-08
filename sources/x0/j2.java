package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class j2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f418802d;

    /* renamed from: e */
    public /* synthetic */ Object f418803e;

    /* renamed from: f */
    public final /* synthetic */ k2 f418804f;

    /* renamed from: g */
    public final /* synthetic */ di5.p f418805g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j2(k2 k2Var, di5.p pVar, Continuation continuation) {
        super(2, continuation);
        this.f418804f = k2Var;
        this.f418805g = pVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        j2 j2Var = new j2(this.f418804f, this.f418805g, continuation);
        j2Var.f418803e = obj;
        return j2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j2) create((p2) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418802d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            p2 p2Var = (p2) this.f418803e;
            k2 k2Var = this.f418804f;
            k2Var.getClass();
            kotlin.jvm.internal.o.g(p2Var, "<set-?>");
            k2Var.f418822b = p2Var;
            this.f418802d = 1;
            if (this.f418805g.invoke(k2Var, this) == aVar) {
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
