package v64;

import com.tencent.mm.sdk.platformtools.m2;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes10.dex */
public final class g extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f379463d;

    /* renamed from: e */
    public final /* synthetic */ q2 f379464e;

    /* renamed from: f */
    public final /* synthetic */ n f379465f;

    /* renamed from: g */
    public final /* synthetic */ di5.a f379466g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(q2 q2Var, n nVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f379464e = q2Var;
        this.f379465f = nVar;
        this.f379466g = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g(this.f379464e, this.f379465f, this.f379466g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f379463d;
        di5.a aVar2 = this.f379466g;
        n nVar = this.f379465f;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f379464e;
            if (((b3) q2Var).Q()) {
                m2.j(nVar.f379478k, "bitmap loading job has been already finished", null);
                aVar2.invoke();
                return f0.f319900a;
            }
            m2.j(nVar.f379478k, "joins the bitmap loading job", null);
            this.f379463d = 1;
            if (((b3) q2Var).S(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        m2.j(nVar.f379478k, "bitmap loading job has been finished", null);
        aVar2.invoke();
        return f0.f319900a;
    }
}
