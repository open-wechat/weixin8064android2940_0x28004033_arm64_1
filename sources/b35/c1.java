package b35;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class c1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11709d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f11710e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ g1 f11711f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.x f11712g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f11713h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(h2 h2Var, g1 g1Var, x25.x xVar, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.f11710e = h2Var;
        this.f11711f = g1Var;
        this.f11712g = xVar;
        this.f11713h = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new c1(this.f11710e, this.f11711f, this.f11712g, this.f11713h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((c1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11709d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            b1 b1Var = new b1(this.f11711f, this.f11712g, this.f11713h);
            this.f11709d = 1;
            if (this.f11710e.a(b1Var, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        throw new oh5.d();
    }
}
