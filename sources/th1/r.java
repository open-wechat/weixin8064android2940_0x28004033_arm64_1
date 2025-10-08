package th1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.b3;
import kotlinx.coroutines.q2;

/* loaded from: classes7.dex */
public final class r extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f364526d;

    /* renamed from: e */
    public final /* synthetic */ v f364527e;

    /* renamed from: f */
    public final /* synthetic */ di5.a f364528f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar, di5.a aVar, Continuation continuation) {
        super(2, continuation);
        this.f364527e = vVar;
        this.f364528f = aVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f364527e, this.f364528f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f364526d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            q2 q2Var = this.f364527e.f364545o;
            if (q2Var == null) {
                kotlin.jvm.internal.o.o("contactHelperInitJob");
                throw null;
            }
            this.f364526d = 1;
            if (((b3) q2Var).S(this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f364528f.invoke();
        return oh5.f0.f319900a;
    }
}
