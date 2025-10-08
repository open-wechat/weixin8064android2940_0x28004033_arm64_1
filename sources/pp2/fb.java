package pp2;

import com.tencent.mm.autogen.mmdata.rpt.MvCardActionReportStruct;

/* loaded from: classes9.dex */
public final class fb {

    /* renamed from: a, reason: collision with root package name */
    public static final fb f329450a = new fb();

    public static final void b(MvCardActionReportStruct struct) {
        kotlin.jvm.internal.o.g(struct, "struct");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicActionReportLogic", "reportMvMusicCardAction, action:" + struct.f56549j + ", scene:" + struct.f56550k, null);
        iv0.r rVarJ = ca3.t.g().j();
        if (rVarJ != null) {
            String str = rVarJ.f272610g;
            struct.f56544e = struct.b("SongName", str != null ? wk5.i0.r(str, ",", " ", false) : null, true);
            String str2 = rVarJ.f272611h;
            struct.f56548i = struct.b("Singer", str2 != null ? wk5.i0.r(str2, ",", " ", false) : null, true);
            struct.f56546g = struct.b("WebUrl", rVarJ.f272616p, true);
            struct.f56547h = struct.b("DataUrl", rVarJ.f272614n, true);
            struct.f56552m = struct.b("AppId", rVarJ.f272620t, true);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MusicActionReportLogic", "song:" + struct.f56544e + ", singer:" + struct.f56548i + ", appId:" + struct.f56552m, null);
        } else {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MusicActionReportLogic", "buildCommonReportStruct, musicWrapper must not be null", null);
        }
        struct.k();
        struct.o();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0078  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void a(com.tencent.mm.storage.i8 r4, boolean r5, boolean r6, java.lang.String r7) {
        /*
            r3 = this;
            java.lang.String r5 = "msg"
            kotlin.jvm.internal.o.g(r4, r5)
            java.lang.String r5 = "fromSourceId"
            kotlin.jvm.internal.o.g(r7, r5)
            com.tencent.mm.autogen.mmdata.rpt.MvShareReportStruct r5 = new com.tencent.mm.autogen.mmdata.rpt.MvShareReportStruct
            r5.<init>()
            java.lang.String r4 = r4.X1()
            rn0.q r4 = rn0.q.u(r4)
            r0 = 1
            if (r4 == 0) goto L78
            java.lang.String r1 = r4.f347423f
            java.lang.String r2 = "SongName"
            java.lang.String r1 = r5.b(r2, r1, r0)
            r5.f56676e = r1
            java.lang.String r1 = r4.f347427g
            java.lang.String r2 = "Singer"
            java.lang.String r1 = r5.b(r2, r1, r0)
            r5.f56687p = r1
            java.lang.String r1 = r4.f347439j
            java.lang.String r2 = "WebUrl"
            java.lang.String r1 = r5.b(r2, r1, r0)
            r5.f56678g = r1
            java.lang.String r1 = r4.U
            java.lang.String r2 = "DataUrl"
            java.lang.String r1 = r5.b(r2, r1, r0)
            r5.f56679h = r1
            java.lang.String r1 = r4.f347415d
            java.lang.String r2 = "AppId"
            java.lang.String r1 = r5.b(r2, r1, r0)
            r5.f56684m = r1
            java.lang.Class<com.tencent.mm.pluginsdk.ui.tools.i0> r1 = com.tencent.mm.pluginsdk.ui.tools.i0.class
            rn0.h r4 = r4.x(r1)
            com.tencent.mm.pluginsdk.ui.tools.i0 r4 = (com.tencent.mm.pluginsdk.ui.tools.i0) r4
            if (r4 == 0) goto L78
            java.lang.String r1 = r4.f181230d
            java.lang.String r2 = "MvObjectId"
            java.lang.String r1 = r5.b(r2, r1, r0)
            r5.f56681j = r1
            java.lang.String r1 = r4.f181231e
            java.lang.String r2 = "MvNonceId"
            java.lang.String r1 = r5.b(r2, r1, r0)
            r5.f56682k = r1
            java.lang.String r4 = r4.f181233g
            java.lang.String r1 = "MvUserId"
            java.lang.String r4 = r5.b(r1, r4, r0)
            r5.f56683l = r4
            oh5.f0 r4 = oh5.f0.f319900a
            goto L79
        L78:
            r4 = 0
        L79:
            if (r4 != 0) goto L7c
            return
        L7c:
            java.lang.String r4 = "FromSourceId"
            java.lang.String r4 = r5.b(r4, r7, r0)
            r5.f56686o = r4
            r0 = 3
            r5.f56680i = r0
            r0 = 2
            r5.f56685n = r0
            if (r6 == 0) goto L8f
            goto L91
        L8f:
            r0 = 1
        L91:
            r5.f56688q = r0
            r5.k()
            r5.o()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: pp2.fb.a(com.tencent.mm.storage.i8, boolean, boolean, java.lang.String):void");
    }
}
