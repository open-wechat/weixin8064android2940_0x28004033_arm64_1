package eb5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f220218d;

    /* renamed from: e */
    public final /* synthetic */ a1 f220219e;

    /* renamed from: f */
    public final /* synthetic */ String f220220f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(a1 a1Var, String str, Continuation continuation) {
        super(2, continuation);
        this.f220219e = a1Var;
        this.f220220f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new g0(this.f220219e, this.f220220f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((g0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f220218d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f220218d = 1;
            if (this.f220219e.g(this.f220220f, this) == aVar) {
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
