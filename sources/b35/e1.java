package b35;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class e1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11723d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f11724e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f11725f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g1 f11726g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x25.x f11727h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e1(h2 h2Var, HashMap map, g1 g1Var, x25.x xVar, Continuation continuation) {
        super(2, continuation);
        this.f11724e = h2Var;
        this.f11725f = map;
        this.f11726g = g1Var;
        this.f11727h = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new e1(this.f11724e, this.f11725f, this.f11726g, this.f11727h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((e1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11723d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            d1 d1Var = new d1(this.f11725f, this.f11726g, this.f11727h);
            this.f11723d = 1;
            if (this.f11724e.a(d1Var, this) == aVar) {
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
