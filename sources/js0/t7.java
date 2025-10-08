package js0;

import gl.ab;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class t7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f283741d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t7(ab abVar, Continuation continuation) {
        super(2, continuation);
        this.f283741d = abVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t7(this.f283741d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        t7 t7Var = (t7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        t7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        bv4.m mVarC = bv4.n0.c(gs4.a.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ab abVar = this.f283741d;
        String field_work_id = abVar.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        gs4.a.mh((gs4.a) mVarC, 34, 8, field_work_id, abVar.field_work_type, 4002, 0, 0L, 0L, 0L, 0L, 0, null, null, null, null, 32736, null);
        return oh5.f0.f319900a;
    }
}
