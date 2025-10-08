package j35;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;
import kotlinx.coroutines.x0;

/* loaded from: classes.dex */
public final class b0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f276527d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f276528e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f276529f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ d0 f276530g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x25.x f276531h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(h2 h2Var, HashMap map, d0 d0Var, x25.x xVar, Continuation continuation) {
        super(2, continuation);
        this.f276528e = h2Var;
        this.f276529f = map;
        this.f276530g = d0Var;
        this.f276531h = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b0(this.f276528e, this.f276529f, this.f276530g, this.f276531h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((b0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f276527d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            a0 a0Var = new a0(this.f276529f, this.f276530g, this.f276531h);
            this.f276527d = 1;
            if (this.f276528e.a(a0Var, this) == aVar) {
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
