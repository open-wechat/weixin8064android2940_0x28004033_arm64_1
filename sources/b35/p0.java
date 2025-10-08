package b35;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11793d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f11794e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashMap f11795f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ r0 f11796g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ x25.x f11797h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(h2 h2Var, HashMap map, r0 r0Var, x25.x xVar, Continuation continuation) {
        super(2, continuation);
        this.f11794e = h2Var;
        this.f11795f = map;
        this.f11796g = r0Var;
        this.f11797h = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f11794e, this.f11795f, this.f11796g, this.f11797h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((p0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11793d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            o0 o0Var = new o0(this.f11795f, this.f11796g, this.f11797h);
            this.f11793d = 1;
            if (this.f11794e.a(o0Var, this) == aVar) {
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
