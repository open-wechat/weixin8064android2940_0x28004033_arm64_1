package b35;

import java.util.HashMap;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class a1 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11689d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f11690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f11691f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f11692g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ g1 f11693h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ x25.x f11694i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ List f11695m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ h2 f11696n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(h2 h2Var, HashMap map, int i16, g1 g1Var, x25.x xVar, List list, h2 h2Var2, Continuation continuation) {
        super(2, continuation);
        this.f11690e = h2Var;
        this.f11691f = map;
        this.f11692g = i16;
        this.f11693h = g1Var;
        this.f11694i = xVar;
        this.f11695m = list;
        this.f11696n = h2Var2;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a1(this.f11690e, this.f11691f, this.f11692g, this.f11693h, this.f11694i, this.f11695m, this.f11696n, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((a1) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11689d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            z0 z0Var = new z0(this.f11691f, this.f11692g, this.f11693h, this.f11694i, this.f11695m, this.f11696n);
            this.f11689d = 1;
            if (this.f11690e.a(z0Var, this) == aVar) {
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
