package ii3;

/* loaded from: classes12.dex */
public final class f0 {
    public f0(kotlin.jvm.internal.i iVar) {
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static org.json.JSONObject a(ii3.f0 r2, android.app.Activity r3, java.lang.String r4, int r5, java.lang.Object r6) {
        /*
            r5 = r5 & 2
            r6 = 0
            if (r5 == 0) goto L6
            r4 = r6
        L6:
            r2.getClass()
            java.lang.Class<w00.e> r2 = w00.e.class
            bv4.m r2 = bv4.n0.c(r2)
            w00.e r2 = (w00.e) r2
            rj2.p r2 = (rj2.p) r2
            r2.getClass()
            com.tencent.mm.protocal.protobuf.FinderFeedReportObject r2 = fk2.k2.f230403b
            r5 = 0
            if (r2 == 0) goto L20
            int r2 = r2.getEnterScene()
            goto L21
        L20:
            r2 = r5
        L21:
            if (r3 == 0) goto L67
            java.lang.Class<zj0.h0> r0 = zj0.h0.class
            bv4.m r0 = bv4.n0.c(r0)
            zj0.h0 r0 = (zj0.h0) r0
            js0.m0 r0 = (js0.m0) r0
            r0.getClass()
            boolean r0 = r3 instanceof com.tencent.mm.mj_publisher.finder.movie_composing.MovieComposingUI
            if (r0 != 0) goto L35
            goto L5e
        L35:
            androidx.appcompat.app.AppCompatActivity r3 = (androidx.appcompat.app.AppCompatActivity) r3
            d05.z r0 = d05.z.f207384a
            d05.v r3 = r0.a(r3)
            java.lang.Class<rq0.pb> r0 = rq0.pb.class
            androidx.lifecycle.c1 r3 = r3.a(r0)
            rq0.pb r3 = (rq0.pb) r3
            rq0.pb r3 = r3.L3()
            com.tencent.maas.moviecomposing.Timeline r3 = r3.i4()
            if (r3 == 0) goto L5e
            com.tencent.maas.model.time.MJTime r3 = r3.l()
            if (r3 == 0) goto L5e
            double r0 = r3.toMilliseconds()
            java.lang.Double r3 = java.lang.Double.valueOf(r0)
            goto L5f
        L5e:
            r3 = r6
        L5f:
            if (r3 == 0) goto L67
            double r0 = r3.doubleValue()
            int r3 = (int) r0
            goto L68
        L67:
            r3 = r5
        L68:
            org.json.JSONObject r0 = new org.json.JSONObject
            r0.<init>()
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L91
            java.lang.String r1 = "enter_scene"
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L91
            if (r4 == 0) goto L7c
            int r1 = r4.length()     // Catch: java.lang.Throwable -> L91
            if (r1 != 0) goto L7d
        L7c:
            r5 = 1
        L7d:
            if (r5 != 0) goto L84
            java.lang.String r5 = "template_id"
            r0.put(r5, r4)     // Catch: java.lang.Throwable -> L91
        L84:
            if (r3 <= 0) goto L8b
            java.lang.String r5 = "preview_timeline_duration"
            r0.put(r5, r3)     // Catch: java.lang.Throwable -> L91
        L8b:
            oh5.f0 r5 = oh5.f0.f319900a     // Catch: java.lang.Throwable -> L91
            kotlin.Result.m311constructorimpl(r5)     // Catch: java.lang.Throwable -> L91
            goto L9b
        L91:
            r5 = move-exception
            kotlin.Result$Companion r1 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            kotlin.Result.m311constructorimpl(r5)
        L9b:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r1 = "[getRecommendExtraInfo] enterScene:"
            r5.<init>(r1)
            r5.append(r2)
            java.lang.String r2 = " templateId:"
            r5.append(r2)
            r5.append(r4)
            java.lang.String r2 = " timelineDuration:"
            r5.append(r2)
            r5.append(r3)
            java.lang.String r2 = r5.toString()
            java.lang.String r3 = "GetListenVideoBgmListHelper"
            com.tencent.mm.sdk.platformtools.m2.j(r3, r2, r6)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: ii3.f0.a(ii3.f0, android.app.Activity, java.lang.String, int, java.lang.Object):org.json.JSONObject");
    }
}
