package oc4;

import com.tencent.mm.autogen.mmdata.rpt.SnsFakeVideoLogStruct;
import com.tencent.mm.sdk.platformtools.m2;
import gl.p0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.y0;

@cv4.b
/* loaded from: classes4.dex */
public final class x extends bv4.w implements rr4.f {

    /* renamed from: d, reason: collision with root package name */
    public final String f317919d = "MicroMsg.RemuxApiImpl";

    public void aa(String workTagId, rr4.e callback) {
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new o(workTagId, this, callback, null), 2, null);
    }

    public void da(String workTageId, long j16, long j17, int i16) {
        kotlin.jvm.internal.o.g(workTageId, "workTageId");
        m2.j(this.f317919d, "reportTimeLineCheckToUpload >> workTagId: " + workTageId + ", muxResult: " + i16 + ", confirmRemuxTime: " + j16 + " muxFinishTime: " + j17, null);
        StringBuilder sb6 = new StringBuilder("reportTimelineCheckUpload >> workTagId: ");
        sb6.append(workTageId);
        sb6.append(", muxResult: ");
        sb6.append(i16);
        m2.j("MicroMsg.FakeVideoTecReporter", sb6.toString(), null);
        SnsFakeVideoLogStruct snsFakeVideoLogStruct = new SnsFakeVideoLogStruct();
        snsFakeVideoLogStruct.f57633d = 12;
        snsFakeVideoLogStruct.f57634e = snsFakeVideoLogStruct.b("WorkId", workTageId, true);
        snsFakeVideoLogStruct.f57635f = i16;
        snsFakeVideoLogStruct.f57638i = j16;
        snsFakeVideoLogStruct.f57641l = j17;
        snsFakeVideoLogStruct.k();
    }

    public sr4.a fa(String workTagId) {
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        p0 p0VarD = rc4.e.f344350a.d(workTagId);
        String str = this.f317919d;
        if (p0VarD == null) {
            m2.e(str, "getBackgroundVideoBasicInfo >> workTagId: " + workTagId + ", is not find", null);
            return null;
        }
        m2.j(str, "getBackgroundVideoBasicInfo >> workTagId: " + workTagId + ", is find", null);
        int i16 = p0VarD.field_work_type;
        String field_work_id = p0VarD.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        long j16 = p0VarD.field_confirm_remux_time_stamp;
        String field_output_video_path = p0VarD.field_output_video_path;
        kotlin.jvm.internal.o.f(field_output_video_path, "field_output_video_path");
        String field_output_thumb_path = p0VarD.field_output_thumb_path;
        kotlin.jvm.internal.o.f(field_output_thumb_path, "field_output_thumb_path");
        return new sr4.a(i16, field_work_id, j16, field_output_video_path, field_output_thumb_path, 0, 0L, p0VarD.field_export_video_duration_ms, null, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, null);
    }

    public void ga(String workTagId, int i16) {
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        m2.j(this.f317919d, "updateWorkTypeByUploadAction >> workTagId: " + workTagId + ", action: " + i16, null);
        kotlinx.coroutines.l.d(y0.b(), p1.f293216c, null, new w(workTagId, this, i16, null), 2, null);
    }
}
