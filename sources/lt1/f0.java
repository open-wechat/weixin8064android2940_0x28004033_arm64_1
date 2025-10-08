package lt1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f300323d;

    /* renamed from: e */
    public final /* synthetic */ g0 f300324e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(g0 g0Var, Continuation continuation) {
        super(2, continuation);
        this.f300324e = g0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f0(this.f300324e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f300323d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            it1.d dVar = new it1.d(this.f300324e.f300327e, "", 0, "");
            this.f300323d = 1;
            obj = ht1.d.a(dVar, this);
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return obj;
    }
}
