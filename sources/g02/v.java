package g02;

import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.m2;
import vz1.s1;

/* loaded from: classes10.dex */
public final class v extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f234689d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f234690e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ m2 f234691f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y f234692g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ s1 f234693h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(m2 m2Var, y yVar, s1 s1Var, Continuation continuation) {
        super(2, continuation);
        this.f234691f = m2Var;
        this.f234692g = yVar;
        this.f234693h = s1Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        v vVar = new v(this.f234691f, this.f234692g, this.f234693h, continuation);
        vVar.f234690e = obj;
        return vVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((v) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f234689d;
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
        s1 s1Var = this.f234693h;
        y yVar = this.f234692g;
        m2 m2Var = this.f234691f;
        if (m2Var != null) {
            u uVar = new u(yVar, s1Var);
            this.f234689d = 1;
            if (m2Var.a(uVar, this) == aVar) {
                return aVar;
            }
            throw new oh5.d();
        }
        us4.h hVarQ3 = yVar.Q3();
        String field_dataId = s1Var.field_dataId;
        kotlin.jvm.internal.o.f(field_dataId, "field_dataId");
        this.f234689d = 2;
        obj = hVarQ3.d(field_dataId, this);
        if (obj == aVar) {
            return aVar;
        }
        ((Number) obj).longValue();
        return oh5.f0.f319900a;
    }
}
