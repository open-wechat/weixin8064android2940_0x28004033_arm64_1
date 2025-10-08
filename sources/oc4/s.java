package oc4;

import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.SnsFakeVideoLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import gl.p0;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;
import r90.u4;
import sy3.h0;
import wk5.i0;

/* loaded from: classes4.dex */
public final class s extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p0 f317903d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(p0 p0Var, Continuation continuation) {
        super(2, continuation);
        this.f317903d = p0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new s(this.f317903d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        s sVar = (s) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        sVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        p0 info = this.f317903d;
        kotlin.jvm.internal.o.g(info, "info");
        m2.j("MicroMsg.FakeVideoTecReporter", "reportWorkTimeOut, " + jCurrentTimeMillis, null);
        SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
        snsFakeVideoLogStruct.f57633d = 4;
        snsFakeVideoLogStruct.f57638i = info.field_confirm_remux_time_stamp;
        snsFakeVideoLogStruct.f57639j = info.field_confirm_publish_video_time_stamp;
        snsFakeVideoLogStruct.f57640k = info.field_start_remux_time_stamp;
        snsFakeVideoLogStruct.f57641l = info.field_remux_success_time_stamp;
        snsFakeVideoLogStruct.f57643n = snsFakeVideoLogStruct.b("EncodeConfig", i0.t(new ei3.r(info.field_encode_target_width, info.field_encode_target_height, info.field_encode_video_bitrate, 0, info.field_encode_frame_rate, info.field_source_video_rotate, 0, 0, false, false, 0, 0, info.field_encode_qp_switch, 0, 12232, null).toString(), ",", ";", false, 4, null), true);
        snsFakeVideoLogStruct.f57644o = info.field_is_sns_double_check;
        snsFakeVideoLogStruct.f57646q = info.field_is_killed_process_restart;
        snsFakeVideoLogStruct.f57635f = info.field_work_code;
        snsFakeVideoLogStruct.f57647r = info.field_tec_enter_scene;
        snsFakeVideoLogStruct.k();
        m2.j("MicroMsg.FakeVideoTecReporter", "reportWorkTimeOut >> " + snsFakeVideoLogStruct.f57638i + ", " + snsFakeVideoLogStruct.f57639j + ", " + snsFakeVideoLogStruct.f57640k + ", " + snsFakeVideoLogStruct.f57641l, null);
        u4 u4Var = (u4) n0.c(u4.class);
        String field_post_session_id = info.field_post_session_id;
        kotlin.jvm.internal.o.f(field_post_session_id, "field_post_session_id");
        ((h0) u4Var).aa(6, field_post_session_id, 0L, 0L);
        return f0.f319900a;
    }
}
