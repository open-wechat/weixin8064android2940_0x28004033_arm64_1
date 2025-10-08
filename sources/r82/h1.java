package r82;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.sq1;

/* loaded from: classes3.dex */
public final class h1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f343213d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f343214e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ sq1 f343215f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(o2 o2Var, sq1 sq1Var, Continuation continuation) {
        super(2, continuation);
        this.f343214e = o2Var;
        this.f343215f = sq1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new h1(this.f343214e, this.f343215f, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((h1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f343213d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            this.f343213d = 1;
            if (kotlinx.coroutines.j1.b(10000L, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        n92.a.K1(this.f343214e, this.f343215f, null, 2, null);
        return oh5.f0.f319900a;
    }
}
