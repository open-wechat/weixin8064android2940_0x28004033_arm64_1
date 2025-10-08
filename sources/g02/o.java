package g02;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m2;
import vz1.s1;

/* loaded from: classes10.dex */
public final class o extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f234645d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f234646e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f234647f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ p f234648g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s1 f234649h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(m2 m2Var, p pVar, s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f234647f = m2Var;
        this.f234648g = pVar;
        this.f234649h = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        o oVar = new o(this.f234647f, this.f234648g, this.f234649h, continuation);
        oVar.f234646e = obj;
        return oVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((o) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234645d;
        if (i16 != 0) {
            if (i16 == 1) {
                ResultKt.throwOnFailure(obj);
                throw new oh5.d();
            }
            if (i16 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            ((Number) obj).longValue();
            return oh5.f0.f319900a;
        }
        ResultKt.throwOnFailure(obj);
        s1 s1Var = this.f234649h;
        p pVar = this.f234648g;
        m2 m2Var = this.f234647f;
        if (m2Var != null) {
            n nVar = new n(pVar, s1Var);
            this.f234645d = 1;
            if (m2Var.a(nVar, this) == aVar) {
                return aVar;
            }
            throw new oh5.d();
        }
        us4.h hVarR3 = pVar.R3();
        String field_dataId = s1Var.field_dataId;
        kotlin.jvm.internal.o.f(field_dataId, "field_dataId");
        this.f234645d = 2;
        obj = hVarR3.d(field_dataId, this);
        if (obj == aVar) {
            return aVar;
        }
        ((Number) obj).longValue();
        return oh5.f0.f319900a;
    }
}
