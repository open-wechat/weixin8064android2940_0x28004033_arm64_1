package v0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g2 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f377456d;

    /* renamed from: e */
    public /* synthetic */ Object f377457e;

    /* renamed from: f */
    public final /* synthetic */ k2 f377458f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g2(k2 k2Var, Continuation continuation) {
        super(2, continuation);
        this.f377458f = k2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        g2 g2Var = new g2(this.f377458f, continuation);
        g2Var.f377457e = obj;
        return g2Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlinx.coroutines.x0 x0Var;
        f2 f2Var;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f377456d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (kotlinx.coroutines.x0) this.f377457e;
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            x0Var = (kotlinx.coroutines.x0) this.f377457e;
            ResultKt.throwOnFailure(obj);
        }
        do {
            f2Var = new f2(this.f377458f, y1.e(x0Var.getF7257e()));
            this.f377457e = x0Var;
            this.f377456d = 1;
        } while (j1.r2.b(f2Var, this) != aVar);
        return aVar;
    }
}
