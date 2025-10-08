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
public final class r extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f317898d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f317899e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f317900f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ x f317901g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rr4.e f317902h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(int i16, int i17, x xVar, rr4.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f317899e = i16;
        this.f317900f = i17;
        this.f317901g = xVar;
        this.f317902h = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new r(this.f317899e, this.f317900f, this.f317901g, this.f317902h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((r) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f317898d;
        f0 f0Var = f0.f319900a;
        if (i16 != 0) {
            if (i16 == 1) {
                ResultKt.throwOnFailure(obj);
            }
            if (i16 == 2) {
                ResultKt.throwOnFailure(obj);
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        rc4.e eVar = rc4.e.f344350a;
        int i17 = this.f317899e;
        int i18 = this.f317900f;
        p0 p0VarC = eVar.c(i17, i18);
        rr4.e eVar2 = this.f317902h;
        x xVar = this.f317901g;
        if (p0VarC == null) {
            m2.e(xVar.f317919d, "getBackgroundVideoBasicInfoBySnsLocalId >> snsLocalId: " + i17 + ", createTime: " + i18 + ", is not find", null);
            o0 o0Var = p1.f293214a;
            f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            q qVar = new q(eVar2, null);
            this.f317898d = 2;
            return kotlinx.coroutines.l.g(f3Var, qVar, this) == aVar ? aVar : f0Var;
        }
        m2.j(xVar.f317919d, "getBackgroundVideoBasicInfoBySnsLocalId >> snsLocalId: " + i17 + ", createTime: " + i18 + ",  is find", null);
        int i19 = p0VarC.field_work_type;
        String field_work_id = p0VarC.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        long j16 = p0VarC.field_confirm_remux_time_stamp;
        String field_output_video_path = p0VarC.field_output_video_path;
        kotlin.jvm.internal.o.f(field_output_video_path, "field_output_video_path");
        String field_output_thumb_path = p0VarC.field_output_thumb_path;
        kotlin.jvm.internal.o.f(field_output_thumb_path, "field_output_thumb_path");
        sr4.a aVar2 = new sr4.a(i19, field_work_id, j16, field_output_video_path, field_output_thumb_path, p0VarC.field_work_code, p0VarC.field_remux_success_time_stamp, 0, p0VarC.field_sns_ext_info, 128, null);
        o0 o0Var2 = p1.f293214a;
        f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        p pVar = new p(eVar2, aVar2, null);
        this.f317898d = 1;
        return kotlinx.coroutines.l.g(f3Var2, pVar, this) == aVar ? aVar : f0Var;
    }
}
