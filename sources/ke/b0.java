package ke;

import io.flutter.embedding.android.RenderMode;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;

/* loaded from: classes12.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288559d;

    /* renamed from: e */
    public final /* synthetic */ q2 f288560e;

    /* renamed from: f */
    public final /* synthetic */ m0 f288561f;

    /* renamed from: g */
    public final /* synthetic */ RenderMode f288562g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(q2 q2Var, m0 m0Var, RenderMode renderMode, Continuation continuation) {
        super(2, continuation);
        this.f288560e = q2Var;
        this.f288561f = m0Var;
        this.f288562g = renderMode;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f288560e, this.f288561f, this.f288562g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((b0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288559d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f288560e;
            if (q2Var != null) {
                this.f288559d = 1;
                if (u2.d(q2Var, this) == aVar) {
                    return aVar;
                }
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        w wVar = this.f288561f.f288651a;
        int i17 = w.f288711n;
        wVar.e(this.f288562g, false);
        return oh5.f0.f319900a;
    }
}
