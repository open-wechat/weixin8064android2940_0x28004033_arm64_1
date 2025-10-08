package f74;

import gf5.uu;
import java.util.Map;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes9.dex */
public final class f3 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f226684d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g3 f226685e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ uu f226686f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f226687g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(g3 g3Var, uu uuVar, Map map, Continuation continuation) {
        super(2, continuation);
        this.f226685e = g3Var;
        this.f226686f = uuVar;
        this.f226687g = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new f3(this.f226685e, this.f226686f, this.f226687g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((f3) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f226684d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            bd0.p1 p1Var = this.f226685e.f226697e;
            kotlin.jvm.internal.o.d(p1Var);
            String strB = this.f226686f.b();
            kotlin.jvm.internal.o.f(strB, "getRouterName(...)");
            this.f226684d = 1;
            if (p1Var.n(strB, this.f226687g, this) == aVar) {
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
