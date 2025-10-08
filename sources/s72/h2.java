package s72;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.qx1;

/* loaded from: classes3.dex */
public final class h2 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f352988d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f352989e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ l2 f352990f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ qx1 f352991g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h2(long j16, l2 l2Var, qx1 qx1Var, Continuation continuation) {
        super(2, continuation);
        this.f352989e = j16;
        this.f352990f = l2Var;
        this.f352991g = qx1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h2(this.f352989e, this.f352990f, this.f352991g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h2) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f352988d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            long j16 = this.f352989e;
            this.f352988d = 1;
            if (kotlinx.coroutines.j1.b(j16 * 1000, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.f352990f.N3(this.f352991g);
        return oh5.f0.f319900a;
    }
}
