package ke;

import io.flutter.embedding.android.RenderMode;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.u2;

/* loaded from: classes12.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f288554d;

    /* renamed from: e */
    public final /* synthetic */ q2 f288555e;

    /* renamed from: f */
    public final /* synthetic */ m0 f288556f;

    /* renamed from: g */
    public final /* synthetic */ RenderMode f288557g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(q2 q2Var, m0 m0Var, RenderMode renderMode, Continuation continuation) {
        super(2, continuation);
        this.f288555e = q2Var;
        this.f288556f = m0Var;
        this.f288557g = renderMode;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a0(this.f288555e, this.f288556f, this.f288557g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f288554d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f288555e;
            if (q2Var != null) {
                this.f288554d = 1;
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
        this.f288556f.f288651a.e(this.f288557g, true);
        return oh5.f0.f319900a;
    }
}
