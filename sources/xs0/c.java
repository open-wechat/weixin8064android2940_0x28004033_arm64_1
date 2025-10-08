package xs0;

import com.tencent.mm.mj_template.sns.compose.widget.j5;
import com.tencent.mm.mj_template.sns.compose.widget.l5;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes6.dex */
public final class c extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f427315d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b2 f427316e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l5 f427317f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(b2 b2Var, l5 l5Var, Continuation continuation) {
        super(2, continuation);
        this.f427316e = b2Var;
        this.f427317f = l5Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c(this.f427316e, this.f427317f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((c) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f427315d;
        l5 l5Var = this.f427317f;
        b2 b2Var = this.f427316e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.p pVar = b2Var.b4().f65971k;
            this.f427315d = 1;
            obj = pVar.invoke(l5Var, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            b2Var.b4().e(((j5) l5Var).f65955a);
        }
        return oh5.f0.f319900a;
    }
}
