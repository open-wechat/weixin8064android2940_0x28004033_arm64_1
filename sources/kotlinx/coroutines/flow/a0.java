package kotlinx.coroutines.flow;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class a0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f292840d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f292841e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j f292842f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a0(j jVar, Continuation continuation) {
        super(2, continuation);
        this.f292842f = jVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        a0 a0Var = new a0(this.f292842f, continuation);
        a0Var.f292841e = obj;
        return a0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a0) create((zk5.r0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f292840d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z zVar = new z((zk5.r0) this.f292841e);
            this.f292840d = 1;
            if (this.f292842f.a(zVar, this) == aVar) {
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
