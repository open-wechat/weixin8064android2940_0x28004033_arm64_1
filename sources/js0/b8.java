package js0;

import gl.ab;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;

/* loaded from: classes4.dex */
public final class b8 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f283431d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b8(ab abVar, Continuation continuation) {
        super(2, continuation);
        this.f283431d = abVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b8(this.f283431d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        b8 b8Var = (b8) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b8Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        gs4.a aVar2 = (gs4.a) bv4.n0.c(gs4.a.class);
        ab abVar = this.f283431d;
        String str = abVar.field_work_id;
        long j16 = abVar.field_confirm_remux_time_stamp;
        long j17 = abVar.field_confirm_publish_video_time_stamp;
        long j18 = abVar.field_start_remux_time_stamp;
        long j19 = abVar.field_remux_success_time_stamp;
        int i16 = abVar.field_is_killed_process_restart;
        int i17 = abVar.field_work_code;
        kotlin.jvm.internal.o.d(aVar2);
        kotlin.jvm.internal.o.d(str);
        gs4.a.mh(aVar2, 34, 4, str, 0, 0, i17, j18, j19, j16, j17, i16, null, null, null, null, 30744, null);
        r90.u4 u4Var = (r90.u4) bv4.n0.c(r90.u4.class);
        String field_post_session_id = abVar.field_post_session_id;
        kotlin.jvm.internal.o.f(field_post_session_id, "field_post_session_id");
        ((sy3.h0) u4Var).aa(6, field_post_session_id, 0L, 0L);
        return oh5.f0.f319900a;
    }
}
