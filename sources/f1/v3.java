package f1;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class v3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f225341d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f225342e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l3 f225343f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v3(l3 l3Var, Continuation continuation) {
        super(2, continuation);
        this.f225343f = l3Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v3 v3Var = new v3(this.f225343f, continuation);
        v3Var.f225342e = obj;
        return v3Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v3) create((l2.a0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f225341d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            l2.a0 a0Var = (l2.a0) this.f225342e;
            this.f225341d = 1;
            if (x2.a(a0Var, this.f225343f, this) == aVar) {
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
