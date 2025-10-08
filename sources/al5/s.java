package al5;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes12.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f4253d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f4254e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ t f4255f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlinx.coroutines.flow.k f4256g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, kotlinx.coroutines.flow.k kVar, Continuation continuation) {
        super(2, continuation);
        this.f4255f = tVar;
        this.f4256g = kVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        s sVar = new s(this.f4255f, this.f4256g, continuation);
        sVar.f4254e = obj;
        return sVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((s) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f4253d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0 x0Var = (x0) this.f4254e;
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            t tVar = this.f4255f;
            kotlinx.coroutines.flow.j jVar = tVar.f4232g;
            r rVar = new r(h0Var, x0Var, tVar, this.f4256g);
            this.f4253d = 1;
            if (jVar.a(rVar, this) == aVar) {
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
