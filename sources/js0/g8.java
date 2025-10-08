package js0;

import gl.ab;

@cv4.b
/* loaded from: classes4.dex */
public final class g8 extends bv4.w implements zj0.o0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f283510d = "MicroMsg.Maas.BackgroundVideoWorkService";

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.Object aa(java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r5 = this;
            boolean r0 = r7 instanceof js0.s7
            if (r0 == 0) goto L13
            r0 = r7
            js0.s7 r0 = (js0.s7) r0
            int r1 = r0.f283724g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f283724g = r1
            goto L18
        L13:
            js0.s7 r0 = new js0.s7
            r0.<init>(r5, r7)
        L18:
            java.lang.Object r7 = r0.f283722e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f283724g
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            java.lang.Object r6 = r0.f283721d
            java.lang.String r6 = (java.lang.String) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L57
        L2b:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r7)
            throw r6
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            java.lang.String r2 = "cancelWork: "
            r7.<init>(r2)
            r7.append(r6)
            java.lang.String r7 = r7.toString()
            r2 = 0
            java.lang.String r4 = r5.f283510d
            com.tencent.mm.sdk.platformtools.m2.j(r4, r7, r2)
            ls0.g5 r7 = ls0.g5.f299614a
            r0.f283721d = r6
            r0.f283724g = r3
            java.lang.Object r7 = r7.o(r0)
            if (r7 != r1) goto L57
            return r1
        L57:
            com.tencent.maas.export.MJExportManager r7 = (com.tencent.maas.export.MJExportManager) r7
            if (r7 == 0) goto L63
            com.tencent.maas.export.c r0 = new com.tencent.maas.export.c
            r0.<init>(r6)
            r7.a(r0)
        L63:
            oh5.f0 r6 = oh5.f0.f319900a
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: js0.g8.aa(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public void da(String workTagId, rr4.e callback) {
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        kotlin.jvm.internal.o.g(callback, "callback");
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new x7(workTagId, this, callback, null), 2, null);
    }

    public sr4.a fa(String workTagId) {
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        ab abVarD = ts0.d.f366763a.d(workTagId);
        String str = this.f283510d;
        if (abVarD == null) {
            com.tencent.mm.sdk.platformtools.m2.e(str, "getBackgroundVideoBasicInfo >> workTagId: " + workTagId + ", is not find", null);
            return null;
        }
        com.tencent.mm.sdk.platformtools.m2.j(str, "getBackgroundVideoBasicInfo >> workTagId: " + workTagId + ", workType: " + abVarD.field_work_type + ", is find", null);
        int i16 = abVarD.field_work_type;
        String field_work_id = abVarD.field_work_id;
        kotlin.jvm.internal.o.f(field_work_id, "field_work_id");
        long j16 = abVarD.field_confirm_remux_time_stamp;
        String field_output_video_path = abVarD.field_output_video_path;
        kotlin.jvm.internal.o.f(field_output_video_path, "field_output_video_path");
        String field_output_thumb_path = abVarD.field_output_thumb_path;
        kotlin.jvm.internal.o.f(field_output_thumb_path, "field_output_thumb_path");
        return new sr4.a(i16, field_work_id, j16, field_output_video_path, field_output_thumb_path, 0, 0L, abVarD.field_export_video_duration_ms, null, com.tencent.mm.plugin.appbrand.jsapi.nfc.r.CTRL_INDEX, null);
    }

    public void ga(String workTagId, int i16) {
        kotlin.jvm.internal.o.g(workTagId, "workTagId");
        com.tencent.mm.sdk.platformtools.m2.j(this.f283510d, "updateWorkTypeByUploadAction >> workTagId: " + workTagId + ", action: " + i16, null);
        kotlinx.coroutines.l.d(kotlinx.coroutines.y0.b(), kotlinx.coroutines.p1.f293216c, null, new f8(workTagId, this, i16, null), 2, null);
    }
}
