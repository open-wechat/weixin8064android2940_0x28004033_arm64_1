package rc2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.g3;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class b2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f344158d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d2 f344159e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ qx1 f344160f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Boolean f344161g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(d2 d2Var, qx1 qx1Var, Boolean bool, Continuation continuation) {
        super(2, continuation);
        this.f344159e = d2Var;
        this.f344160f = qx1Var;
        this.f344161g = bool;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b2(this.f344159e, this.f344160f, this.f344161g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((b2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f344158d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d2 d2Var = this.f344159e;
            kotlinx.coroutines.flow.i2 i2Var = d2Var.f344171n;
            a2 a2Var = new a2(d2Var, this.f344160f, this.f344161g);
            this.f344158d = 1;
            if (((g3) i2Var).a(a2Var, this) == aVar) {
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
