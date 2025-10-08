package al5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class t0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f4258d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4259e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f4260f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t0(kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f4260f = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        t0 t0Var = new t0(this.f4260f, continuation);
        t0Var.f4259e = obj;
        return t0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t0) create(obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4258d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            Object obj2 = this.f4259e;
            this.f4258d = 1;
            if (this.f4260f.emit(obj2, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return oh5.f0.f319900a;
    }
}
