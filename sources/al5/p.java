package al5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes7.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f4235d;

    /* renamed from: e */
    public final /* synthetic */ t f4236e;

    /* renamed from: f */
    public final /* synthetic */ kotlinx.coroutines.flow.k f4237f;

    /* renamed from: g */
    public final /* synthetic */ Object f4238g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(t tVar, kotlinx.coroutines.flow.k kVar, Object obj, Continuation continuation) {
        super(2, continuation);
        this.f4236e = tVar;
        this.f4237f = kVar;
        this.f4238g = obj;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p(this.f4236e, this.f4237f, this.f4238g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((p) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4235d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            di5.q qVar = this.f4236e.f4257h;
            this.f4235d = 1;
            if (qVar.invoke(this.f4237f, this.f4238g, this) == aVar) {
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
