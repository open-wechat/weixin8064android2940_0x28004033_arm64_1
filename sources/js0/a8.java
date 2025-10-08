package js0;

import gl.ab;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class a8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f283410d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f283411e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f283412f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ g8 f283413g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ rr4.e f283414h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a8(int i16, int i17, g8 g8Var, rr4.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f283411e = i16;
        this.f283412f = i17;
        this.f283413g = g8Var;
        this.f283414h = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a8(this.f283411e, this.f283412f, this.f283413g, this.f283414h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((a8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283410d;
        oh5.f0 f0Var = oh5.f0.f319900a;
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
        ts0.d dVar = ts0.d.f366763a;
        int i17 = this.f283411e;
        int i18 = this.f283412f;
        ab abVarC = dVar.c(i17, i18);
        rr4.e eVar = this.f283414h;
        g8 g8Var = this.f283413g;
        if (abVarC == null) {
            com.tencent.mm.sdk.platformtools.m2.e(g8Var.f283510d, "getBackgroundVideoBasicInfoBySnsLocalId >> snsLocalId: " + i17 + ", createTime: " + i18 + ", is not find", null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            z7 z7Var = new z7(eVar, null);
            this.f283410d = 2;
            return kotlinx.coroutines.l.g(f3Var, z7Var, this) == aVar ? aVar : f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j(g8Var.f283510d, "getBackgroundVideoBasicInfoBySnsLocalId >> snsLocalId: " + i17 + ", createTime: " + i18 + ", workType: " + abVarC.field_work_type + ", is find", null);
        int i19 = abVarC.field_work_type;
        String field_work_id = abVarC.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        long j16 = abVarC.field_confirm_remux_time_stamp;
        String field_output_video_path = abVarC.field_output_video_path;
        kotlin.jvm.internal.o.f(field_output_video_path, "field_output_video_path");
        String field_output_thumb_path = abVarC.field_output_thumb_path;
        kotlin.jvm.internal.o.f(field_output_thumb_path, "field_output_thumb_path");
        sr4.a aVar2 = new sr4.a(i19, field_work_id, j16, field_output_video_path, field_output_thumb_path, abVarC.field_work_code, abVarC.field_remux_success_time_stamp, 0, abVarC.field_sns_ext_info, 128, null);
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        y7 y7Var = new y7(eVar, aVar2, null);
        this.f283410d = 1;
        return kotlinx.coroutines.l.g(f3Var2, y7Var, this) == aVar ? aVar : f0Var;
    }
}
