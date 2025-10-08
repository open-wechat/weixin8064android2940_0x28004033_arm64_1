package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.an0;
import wq4.cu2;

/* loaded from: classes2.dex */
public final class m3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f353130d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ n3 f353131e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ an0 f353132f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ cu2 f353133g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m3(n3 n3Var, an0 an0Var, cu2 cu2Var, Continuation continuation) {
        super(2, continuation);
        this.f353131e = n3Var;
        this.f353132f = an0Var;
        this.f353133g = cu2Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m3(this.f353131e, this.f353132f, this.f353133g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((m3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f353130d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f353130d = 1;
            if (n3.M3(this.f353131e, this.f353132f, this.f353133g, this) == aVar) {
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
