package oc4;

import com.tencent.mm.sdk.platformtools.m2;
import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.f3;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class j extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317879d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f317880e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f317881f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f317882g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(int i16, int i17, x xVar, Continuation continuation) {
        super(2, continuation);
        this.f317880e = i16;
        this.f317881f = i17;
        this.f317882g = xVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new j(this.f317880e, this.f317881f, this.f317882g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((j) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317879d;
        f0 f0Var = f0.f319900a;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            rc4.e eVar = rc4.e.f344350a;
            int i17 = this.f317881f;
            int i18 = this.f317880e;
            p0 p0VarC = eVar.c(i18, i17);
            x xVar = this.f317882g;
            if (p0VarC == null) {
                m2.e(xVar.f317919d, "deleteTimeLineFeedFakeVideo get info is null " + i18, null);
                return f0Var;
            }
            m2.j(xVar.f317919d, "deleteTimeLineFeedFakeVideo >> workType: " + p0VarC.field_work_type, null);
            if (p0VarC.field_work_type != 4007) {
                String field_work_id = p0VarC.field_work_id;
                kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
                eVar.f(field_work_id, 4010);
            }
            sc4.a.f354773a.a(p0VarC.field_work_id);
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            i iVar = new i(p0VarC, null);
            this.f317879d = 1;
            if (kotlinx.coroutines.l.g(f3Var, iVar, this) == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return f0Var;
    }
}
