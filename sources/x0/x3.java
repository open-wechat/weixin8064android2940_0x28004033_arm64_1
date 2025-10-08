package x0;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes12.dex */
public final class x3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f419024d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ di5.q f419025e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h2 f419026f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l2.s f419027g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x3(di5.q qVar, h2 h2Var, l2.s sVar, Continuation continuation) {
        super(2, continuation);
        this.f419025e = qVar;
        this.f419026f = h2Var;
        this.f419027g = sVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x3(this.f419025e, this.f419026f, this.f419027g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f419024d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z1.e eVar = new z1.e(this.f419027g.f295239c);
            this.f419024d = 1;
            if (this.f419025e.invoke(this.f419026f, eVar, this) == aVar) {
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
