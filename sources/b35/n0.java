package b35;

import java.util.HashMap;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.h2;

/* loaded from: classes.dex */
public final class n0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f11783d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ h2 f11784e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f11785f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x25.x f11786g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ HashMap f11787h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(h2 h2Var, r0 r0Var, x25.x xVar, HashMap map, Continuation continuation) {
        super(2, continuation);
        this.f11784e = h2Var;
        this.f11785f = r0Var;
        this.f11786g = xVar;
        this.f11787h = map;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new n0(this.f11784e, this.f11785f, this.f11786g, this.f11787h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        ((n0) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        return uh5.a.f373049d;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f11783d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            m0 m0Var = new m0(this.f11785f, this.f11786g, this.f11787h);
            this.f11783d = 1;
            if (this.f11784e.a(m0Var, this) == aVar) {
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
