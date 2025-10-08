package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes.dex */
public final class j5 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f430963d;

    /* renamed from: e, reason: collision with root package name */
    public int f430964e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f430965f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j5(kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f430965f = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j5(this.f430965f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j5) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430964e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            kotlin.jvm.internal.h0 h0Var = this.f430965f;
            this.f430963d = h0Var;
            this.f430964e = 1;
            th5.n nVar = new th5.n(uh5.f.b(this));
            h0Var.f292782d = nVar;
            obj = nVar.a();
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
