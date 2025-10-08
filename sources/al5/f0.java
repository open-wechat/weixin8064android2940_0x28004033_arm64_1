package al5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class f0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f4196d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4197e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.q f4198f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f4199g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(di5.q qVar, kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f4198f = qVar;
        this.f4199g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        f0 f0Var = new f0(this.f4198f, this.f4199g, continuation);
        f0Var.f4197e = obj;
        return f0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4196d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f4197e;
            this.f4196d = 1;
            if (this.f4198f.invoke(x0Var, this.f4199g, this) == aVar) {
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
