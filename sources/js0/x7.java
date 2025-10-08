package js0;

import gl.ab;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class x7 extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f283810d;

    /* renamed from: e */
    public final /* synthetic */ String f283811e;

    /* renamed from: f */
    public final /* synthetic */ g8 f283812f;

    /* renamed from: g */
    public final /* synthetic */ rr4.e f283813g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x7(String str, g8 g8Var, rr4.e eVar, Continuation continuation) {
        super(2, continuation);
        this.f283811e = str;
        this.f283812f = g8Var;
        this.f283813g = eVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new x7(this.f283811e, this.f283812f, this.f283813g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((x7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f283810d;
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
        String str = this.f283811e;
        ab abVarD = dVar.d(str);
        rr4.e eVar = this.f283813g;
        g8 g8Var = this.f283812f;
        if (abVarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e(g8Var.f283510d, "getBackgroundVideoBasicInfo >> workTagId: " + str + ", is not find", null);
            kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
            kotlinx.coroutines.f3 f3Var = kotlinx.coroutines.internal.b0.f293133a;
            w7 w7Var = new w7(eVar, null);
            this.f283810d = 2;
            return kotlinx.coroutines.l.g(f3Var, w7Var, this) == aVar ? aVar : f0Var;
        }
        com.tencent.mm.sdk.platformtools.m2.j(g8Var.f283510d, "getBackgroundVideoBasicInfo >> workTagId: " + str + ", workType: " + abVarD.field_work_type + ", is find", null);
        int i17 = abVarD.field_work_type;
        String field_work_id = abVarD.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        long j16 = abVarD.field_confirm_remux_time_stamp;
        String field_output_video_path = abVarD.field_output_video_path;
        kotlin.jvm.internal.o.f(field_output_video_path, "field_output_video_path");
        String field_output_thumb_path = abVarD.field_output_thumb_path;
        kotlin.jvm.internal.o.f(field_output_thumb_path, "field_output_thumb_path");
        sr4.a aVar2 = new sr4.a(i17, field_work_id, j16, field_output_video_path, field_output_thumb_path, 0, 0L, 0, null, 480, null);
        kotlinx.coroutines.o0 o0Var2 = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.f3 f3Var2 = kotlinx.coroutines.internal.b0.f293133a;
        v7 v7Var = new v7(eVar, aVar2, null);
        this.f283810d = 1;
        return kotlinx.coroutines.l.g(f3Var2, v7Var, this) == aVar ? aVar : f0Var;
    }
}
