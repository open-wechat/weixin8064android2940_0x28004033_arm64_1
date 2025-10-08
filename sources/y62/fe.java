package y62;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes3.dex */
public final class fe extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f430635d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ge f430636e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f430637f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f430638g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fe(ge geVar, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f430636e = geVar;
        this.f430637f = i16;
        this.f430638g = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new fe(this.f430636e, this.f430637f, this.f430638g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((fe) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f430635d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            zk5.y0 y0Var = this.f430636e.f430728o;
            oh5.l lVar = new oh5.l(new Integer(this.f430637f), new Integer(this.f430638g));
            this.f430635d = 1;
            if (((zk5.o) y0Var).p(lVar, this) == aVar) {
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
