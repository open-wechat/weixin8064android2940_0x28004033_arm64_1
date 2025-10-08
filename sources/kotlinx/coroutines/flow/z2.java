package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class z2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f293116d;

    /* renamed from: e */
    public /* synthetic */ Object f293117e;

    /* renamed from: f */
    public final /* synthetic */ e3 f293118f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z2(e3 e3Var, Continuation continuation) {
        super(2, continuation);
        this.f293118f = e3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        z2 z2Var = new z2(this.f293118f, continuation);
        z2Var.f293117e = obj;
        return z2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((z2) create((k) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f293116d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            y2 y2Var = new y2(new kotlin.jvm.internal.c0(), (k) this.f293117e);
            this.f293116d = 1;
            if (this.f293118f.a(y2Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
