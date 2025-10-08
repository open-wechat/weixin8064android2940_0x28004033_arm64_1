package hi2;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import sf2.j5;

/* loaded from: classes2.dex */
public final class z0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f261913d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f261914e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j5 f261915f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f261916g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f261917h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ a1 f261918i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(long j16, j5 j5Var, Object obj, boolean z16, a1 a1Var, Continuation continuation) {
        super(2, continuation);
        this.f261914e = j16;
        this.f261915f = j5Var;
        this.f261916g = obj;
        this.f261917h = z16;
        this.f261918i = a1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new z0(this.f261914e, this.f261915f, this.f261916g, this.f261917h, this.f261918i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((z0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f261913d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a2 a2Var = new a2(-1, this.f261914e, this.f261915f, this.f261916g, this.f261917h);
            this.f261913d = 1;
            if (this.f261918i.G3(a2Var, this) == aVar) {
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
