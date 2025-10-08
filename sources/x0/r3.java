package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class r3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f418934d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f418935e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f418936f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l2.s f418937g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r3(di5.q qVar, h2 h2Var, l2.s sVar, Continuation continuation) {
        super(2, continuation);
        this.f418935e = qVar;
        this.f418936f = h2Var;
        this.f418937g = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r3(this.f418935e, this.f418936f, this.f418937g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f418934d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z1.e eVar = new z1.e(this.f418937g.f295239c);
            this.f418934d = 1;
            if (this.f418935e.invoke(this.f418936f, eVar, this) == aVar) {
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
