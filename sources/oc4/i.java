package oc4;

import bv4.n0;
import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import r90.u4;
import sy3.h0;

/* loaded from: classes4.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f317878d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f317878d = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f317878d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qc4.g gVar = qc4.g.f335536a;
        p0 p0Var = this.f317878d;
        String field_work_id = p0Var.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        gVar.a(11, field_work_id, p0Var.field_work_type, 4010);
        u4 u4Var = (u4) n0.c(u4.class);
        String field_post_session_id = p0Var.field_post_session_id;
        kotlin.jvm.internal.o.f(field_post_session_id, "field_post_session_id");
        ((h0) u4Var).aa(5, field_post_session_id, 0L, 0L);
        return f0.f319900a;
    }
}
