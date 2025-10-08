package hi2;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes2.dex */
public final class x0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f261901d;

    /* renamed from: e */
    public final /* synthetic */ a1 f261902e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x0(a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f261902e = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x0(this.f261902e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261901d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a1 a1Var = this.f261902e;
            a0 a0Var = a1Var.f261759h;
            if (a0Var != null) {
                w0 w0Var = new w0(a1Var, a0Var, null);
                this.f261901d = 1;
                obj = a1.A3(a1Var, w0Var, this);
                if (obj == aVar) {
                    return aVar;
                }
            }
            return oh5.f0.f319900a;
        }
        if (i16 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        m2.j("Finder.NewLoader", "refresh cost:" + ((Number) obj).longValue(), null);
        return oh5.f0.f319900a;
    }
}
