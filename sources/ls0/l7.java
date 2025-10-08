package ls0;

import com.tencent.maas.instamovie.MJExportSettings;
import com.tencent.maas.instamovie.MJMovieOptions;
import com.tencent.maas.instamovie.MJMovieOutroInfo;
import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.MJMovieSessionState;
import com.tencent.maas.instamovie.mediafoundation.FrameRate;
import com.tencent.maas.model.MJMusicInfo;
import com.tencent.maas.model.MJTemplateInfo;
import com.tencent.maas.model.time.MJTime;
import com.tencent.maas.model.time.MJTimeRange;
import com.tencent.mm.autogen.mmdata.rpt.MaaSCreationReportStruct;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public final class l7 {

    /* renamed from: a */
    public final MJMovieSession f299793a;

    /* renamed from: b */
    public final os0.h f299794b;

    /* renamed from: c */
    public MJMovieOptions f299795c;

    /* renamed from: d */
    public final oh5.g f299796d;

    /* renamed from: e */
    public final kotlinx.coroutines.x0 f299797e;

    /* renamed from: f */
    public kotlinx.coroutines.q2 f299798f;

    public l7(MJMovieSession movieSession, os0.h initialPatams) {
        kotlin.jvm.internal.o.g(movieSession, "movieSession");
        kotlin.jvm.internal.o.g(initialPatams, "initialPatams");
        this.f299793a = movieSession;
        this.f299794b = initialPatams;
        movieSession.setTextResolver(j5.f299716a);
        this.f299795c = d(initialPatams.f321881b, initialPatams.f321882c);
        this.f299796d = oh5.h.a(r5.f299967d);
        this.f299797e = kotlinx.coroutines.y0.b();
    }

    public static final MJMovieOutroInfo a(l7 l7Var) {
        return (MJMovieOutroInfo) ((oh5.n) l7Var.f299796d).getValue();
    }

    public static final kotlinx.coroutines.flow.j b(l7 l7Var, b0 b0Var, MJExportSettings exportSettings, boolean z16) throws JSONException {
        l7Var.getClass();
        String str = b0Var.f299445a;
        if (z16) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "retry export", null);
            com.tencent.mm.vfs.r6 r6Var = new com.tencent.mm.vfs.r6(str);
            if (r6Var.m()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "delete previous video file", null);
                r6Var.l();
            }
        }
        String strI = com.tencent.mm.vfs.w6.i(str, true);
        if (strI == null) {
            strI = str;
        }
        kotlin.jvm.internal.o.d(strI);
        ms0.f fVar = ms0.f.f306478a;
        MJMovieSession mJMovieSession = l7Var.f299793a;
        MJTemplateInfo currentTemplateInfo = mJMovieSession.getCurrentTemplateInfo();
        String templateID = currentTemplateInfo != null ? currentTemplateInfo.getTemplateID() : null;
        if (templateID == null) {
            templateID = "";
        }
        MJMusicInfo currentMusicInfo = mJMovieSession.getCurrentMusicInfo();
        String musicID = currentMusicInfo != null ? currentMusicInfo.getMusicID() : null;
        String str2 = musicID != null ? musicID : "";
        MJMovieOptions movieOption = l7Var.f299795c;
        kotlin.jvm.internal.o.g(movieOption, "movieOption");
        kotlin.jvm.internal.o.g(exportSettings, "exportSettings");
        MaaSCreationReportStruct maaSCreationReportStruct = ms0.f.f306480c;
        maaSCreationReportStruct.f56076n = maaSCreationReportStruct.b("exportTemplateId", wk5.i0.r(templateID, ",", ";", false), true);
        MaaSCreationReportStruct maaSCreationReportStruct2 = ms0.f.f306480c;
        maaSCreationReportStruct2.f56077o = maaSCreationReportStruct2.b("exportMusicId", wk5.i0.r(str2, ",", ";", false), true);
        ms0.f.f306480c.f56072j = (movieOption.isBGMMuted() ? 0 : 4) | (movieOption.isOSTMuted() ? 0 : 2) | 1;
        MaaSCreationReportStruct maaSCreationReportStruct3 = ms0.f.f306480c;
        JSONObject jSONObject = new JSONObject();
        FrameRate frameRate = exportSettings.getFrameRate();
        kotlin.jvm.internal.o.f(frameRate, "getFrameRate(...)");
        int typeId = frameRate.getType().getTypeId();
        jSONObject.put("f", typeId != 5 ? typeId != 8 ? 1 : 60 : 30);
        int videoBitsPerFrame = exportSettings.getVideoBitsPerFrame();
        FrameRate frameRate2 = exportSettings.getFrameRate();
        kotlin.jvm.internal.o.f(frameRate2, "getFrameRate(...)");
        int typeId2 = frameRate2.getType().getTypeId();
        jSONObject.put("vb", videoBitsPerFrame * (typeId2 != 5 ? typeId2 != 8 ? 1 : 60 : 30));
        jSONObject.put("ab", exportSettings.getAverageAudioBitRate());
        jSONObject.put("maxgop", exportSettings.getMaxKeyframeInterval());
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        maaSCreationReportStruct3.f56078p = maaSCreationReportStruct3.b("exportParams", wk5.i0.r(string, ",", ";", false), true);
        return pc.b(!z16 ? "260" : "261", new a6(str, strI, exportSettings, l7Var, b0Var, System.currentTimeMillis()), new d6(l7Var), false);
    }

    public static /* synthetic */ Object p(l7 l7Var, MJTime ZeroTime, MJTimeRange mJTimeRange, Continuation continuation, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            ZeroTime = MJTime.ZeroTime;
            kotlin.jvm.internal.o.f(ZeroTime, "ZeroTime");
        }
        if ((i16 & 2) != 0) {
            mJTimeRange = null;
        }
        return l7Var.o(ZeroTime, mJTimeRange, continuation);
    }

    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0013  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x004b  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x006c  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x007f -> B:73:0x0082). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object c(java.lang.String r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            boolean r0 = r10 instanceof ls0.k5
            if (r0 == 0) goto L13
            r0 = r10
            ls0.k5 r0 = (ls0.k5) r0
            int r1 = r0.f299759i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299759i = r1
            goto L18
        L13:
            ls0.k5 r0 = new ls0.k5
            r0.<init>(r8, r10)
        L18:
            java.lang.Object r10 = r0.f299757g
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299759i
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L3c
            if (r2 != r4) goto L34
            int r9 = r0.f299756f
            java.lang.Object r2 = r0.f299755e
            java.lang.String r2 = (java.lang.String) r2
            java.lang.Object r5 = r0.f299754d
            ls0.l7 r5 = (ls0.l7) r5
            kotlin.ResultKt.throwOnFailure(r10)
            r10 = r9
            r9 = r2
            goto L82
        L34:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r10)
            throw r9
        L3c:
            kotlin.ResultKt.throwOnFailure(r10)
            r5 = r8
            r10 = r3
        L41:
            com.tencent.maas.instamovie.MJMovieSession r2 = r5.f299793a
            com.tencent.maas.instamovie.MJMovieSessionState r2 = r2.getCurrentState()
            com.tencent.maas.instamovie.MJMovieSessionState r6 = com.tencent.maas.instamovie.MJMovieSessionState.Updating
            if (r2 != r6) goto L4d
            r2 = r4
            goto L4e
        L4d:
            r2 = r3
        L4e:
            if (r2 != 0) goto L6c
            com.tencent.maas.instamovie.MJMovieSession r2 = r5.f299793a
            com.tencent.maas.instamovie.MJMovieSessionState r6 = r2.getCurrentState()
            com.tencent.maas.instamovie.MJMovieSessionState r7 = com.tencent.maas.instamovie.MJMovieSessionState.Switching
            if (r6 != r7) goto L5c
            r6 = r4
            goto L5d
        L5c:
            r6 = r3
        L5d:
            if (r6 != 0) goto L6c
            com.tencent.maas.instamovie.MJMovieSessionState r2 = r2.getCurrentState()
            com.tencent.maas.instamovie.MJMovieSessionState r6 = com.tencent.maas.instamovie.MJMovieSessionState.Recreating
            if (r2 != r6) goto L69
            r2 = r4
            goto L6a
        L69:
            r2 = r3
        L6a:
            if (r2 == 0) goto L9f
        L6c:
            r2 = 5
            if (r10 >= r2) goto L9f
            int r10 = r10 + 1
            r0.f299754d = r5
            r0.f299755e = r9
            r0.f299756f = r10
            r0.f299759i = r4
            r6 = 300(0x12c, double:1.48E-321)
            java.lang.Object r2 = kotlinx.coroutines.j1.b(r6, r0)
            if (r2 != r1) goto L82
            return r1
        L82:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "awaitSessionStateToEnterSwitch: force delay "
            r2.<init>(r6)
            r2.append(r9)
            java.lang.String r6 = ", delayCount:"
            r2.append(r6)
            r2.append(r10)
            java.lang.String r2 = r2.toString()
            r6 = 0
            java.lang.String r7 = "MicroMsg.MaasMovieSessionManager"
            com.tencent.mm.sdk.platformtools.m2.j(r7, r2, r6)
            goto L41
        L9f:
            oh5.f0 r9 = oh5.f0.f319900a
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.l7.c(java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final MJMovieOptions d(boolean z16, boolean z17) {
        int iOptInt;
        yf.c cVarA;
        MJTime mJTimeFromSeconds;
        boolean z18 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_finder_maas_enable_video_transcode_opt, v55.y.RepairerConfig_Maas_DisableVideoTranscodeOpt_Int, 1) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasAlbumTemplateGlobalConfig", "isEnableVideoTranscodeOptimize: " + z18, null);
        int iF = um0.n.f374270d.f();
        String strFa = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Fa(iw1.d0.clicfg_finder_maas_enable_video_transcode_dimen_limit, "", true);
        if (strFa == null || strFa.length() == 0) {
            cVarA = null;
        } else {
            try {
                JSONArray jSONArray = new JSONArray(strFa);
                int length = jSONArray.length();
                int i16 = 0;
                while (true) {
                    iOptInt = -1;
                    if (i16 >= length) {
                        break;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i16);
                    if (jSONObjectOptJSONObject != null) {
                        int iOptInt2 = jSONObjectOptJSONObject.optInt("rating", -1);
                        iOptInt = jSONObjectOptJSONObject.optInt("limit", -1);
                        if (iOptInt2 == iF) {
                            break;
                        }
                    }
                    i16++;
                }
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasAlbumTemplateGlobalConfig", "videoTranscodeDimensionLimit: " + iOptInt + ", gpuRating:" + iF, null);
                cVarA = (iOptInt <= 0 || !as0.a0.f8843e.containsKey(Integer.valueOf(iOptInt))) ? null : yf.c.a(iOptInt);
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.MaasAlbumTemplateGlobalConfig", e16, "parse videoTranscodeDimensionLimit error", new Object[0]);
            }
        }
        boolean z19 = ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_finder_maas_disable_ai_analysis, v55.y.RepairerConfig_Maas_DisableAiAnalysis_Int, 0) == 1;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasAlbumTemplateGlobalConfig", "disableAiAnalysis: " + z19, null);
        MJMovieOptions mJMovieOptions = new MJMovieOptions(true, z17, z16, false, 0.0f, z18, cVarA, z19 ^ true, (float) ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).ya(iw1.d0.clicfg_maas_preproc_timeout_limit, v55.y.RepairerConfig_Maas_PreprocTimeoutLimit_Int, 20));
        os0.h hVar = this.f299794b;
        Integer numValueOf = Integer.valueOf(hVar.f321883d);
        if ((Boolean.valueOf(numValueOf.intValue() > 0).booleanValue() ? numValueOf : null) == null || (mJTimeFromSeconds = MJTime.fromSeconds(r14.intValue())) == null) {
            mJTimeFromSeconds = MJTime.PositiveInfinityTime;
        }
        mJMovieOptions.setMaxDuration(mJTimeFromSeconds);
        mJMovieOptions.setShouldRetainOriginalMediaDuration(hVar.f321884e);
        mJMovieOptions.setShouldAutoRecommendBGM(hVar.f321887h);
        mJMovieOptions.setShouldRecommendBGMForRecommendedTemplates(hVar.f321889j);
        mJMovieOptions.setRetainOriginalMediaDurationThreshold(MJTime.fromSeconds(hVar.f321886g));
        mJMovieOptions.setDefaultTemplateIDs(hVar.f321885f);
        return mJMovieOptions;
    }

    public final String e() {
        StringBuilder sb6 = new StringBuilder("maas_");
        rg0.m mVarB = rg0.j1.b();
        sb6.append(rj.v.a(mVarB != null ? mVarB.h() : 0));
        sb6.append('_');
        sb6.append(System.currentTimeMillis());
        return sb6.toString();
    }

    public final pf.n f() {
        Object objM311constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(pf.n.parseFrom(this.f299793a.getTemplateAnalysisPbData()));
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        if (Result.m317isFailureimpl(objM311constructorimpl)) {
            objM311constructorimpl = null;
        }
        return (pf.n) objM311constructorimpl;
    }

    public final boolean g() {
        return this.f299793a.getCurrentState() == MJMovieSessionState.Playing;
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object h(com.tencent.maas.model.MJTemplateBuildResult r8, kotlin.coroutines.Continuation r9) {
        /*
            r7 = this;
            boolean r0 = r9 instanceof ls0.x5
            if (r0 == 0) goto L13
            r0 = r9
            ls0.x5 r0 = (ls0.x5) r0
            int r1 = r0.f300162h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f300162h = r1
            goto L18
        L13:
            ls0.x5 r0 = new ls0.x5
            r0.<init>(r7, r9)
        L18:
            java.lang.Object r9 = r0.f300160f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f300162h
            r3 = 2
            r4 = 1
            r5 = 0
            if (r2 == 0) goto L3f
            if (r2 == r4) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r9)
            goto L7c
        L2b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r9)
            throw r8
        L33:
            java.lang.Object r8 = r0.f300159e
            com.tencent.maas.model.MJTemplateBuildResult r8 = (com.tencent.maas.model.MJTemplateBuildResult) r8
            java.lang.Object r2 = r0.f300158d
            ls0.l7 r2 = (ls0.l7) r2
            kotlin.ResultKt.throwOnFailure(r9)
            goto L68
        L3f:
            kotlin.ResultKt.throwOnFailure(r9)
            java.lang.String r9 = r8.getTemplateId()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "switchTemplateWithV2: start "
            r2.<init>(r6)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            java.lang.String r6 = "MicroMsg.MaasMovieSessionManager"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r2, r5)
            r0.f300158d = r7
            r0.f300159e = r8
            r0.f300162h = r4
            java.lang.Object r9 = r7.c(r9, r0)
            if (r9 != r1) goto L67
            return r1
        L67:
            r2 = r7
        L68:
            ls0.y5 r9 = new ls0.y5
            r9.<init>(r2, r8)
            r0.f300158d = r5
            r0.f300159e = r5
            r0.f300162h = r3
            java.lang.String r8 = "226"
            java.lang.Object r9 = ls0.pc.h(r8, r9, r0)
            if (r9 != r1) goto L7c
            return r1
        L7c:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.l7.h(com.tencent.maas.model.MJTemplateBuildResult, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final boolean i() {
        return this.f299793a.getCurrentState() == MJMovieSessionState.Ready;
    }

    public final Object j(String str, String str2, Continuation continuation) {
        kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(continuation), 1);
        rVar.j();
        int iRequestTemplateRecommend = this.f299793a.requestTemplateRecommend(str, this.f299794b.f321889j, ph5.c0.j(str2), new f6(rVar));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "recommendNext: reqRecommend " + str + ", " + iRequestTemplateRecommend, null);
        if (iRequestTemplateRecommend == 0) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasMovieSessionManager", "recommendNext: req recommend error", null);
        }
        rVar.l(new e6(iRequestTemplateRecommend, this));
        Object objI = rVar.i();
        uh5.a aVar = uh5.a.f373049d;
        return objI;
    }

    public final void k() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "release", null);
        g5.f299614a.getClass();
        MJMovieSession movieSession = this.f299793a;
        kotlin.jvm.internal.o.g(movieSession, "movieSession");
        g5.f299626m = kotlinx.coroutines.l.d(g5.f299625l, null, null, new x4(movieSession, null), 3, null);
    }

    public final void l(boolean z16, boolean z17) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "setMovieOption() called with: musicMuted = " + z16 + ", originMuted = " + z17, null);
        this.f299795c = d(z16, z17);
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x0146  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final kotlinx.coroutines.flow.j m(java.lang.String r17, java.lang.String r18, java.lang.String r19, java.util.List r20, boolean r21, long r22, com.tencent.maas.instamovie.MJMovieSession.OnComplete r24) {
        /*
            Method dump skipped, instructions count: 459
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.l7.m(java.lang.String, java.lang.String, java.lang.String, java.util.List, boolean, long, com.tencent.maas.instamovie.MJMovieSession$OnComplete):kotlinx.coroutines.flow.j");
    }

    public final kotlinx.coroutines.flow.j n(List mediaInfo, String str, boolean z16, MJMovieSession.OnComplete onRecommendReady) {
        kotlin.jvm.internal.o.g(mediaInfo, "mediaInfo");
        kotlin.jvm.internal.o.g(onRecommendReady, "onRecommendReady");
        String value = e();
        kotlin.jvm.internal.o.g(value, "value");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "setSessionKey " + value + ", field: " + ms0.a.f306465a, null);
        ms0.a.f306465a = value;
        ms0.f fVar = ms0.f.f306478a;
        ms0.f.f306481d = kotlinx.coroutines.l.d(ms0.f.f306479b, null, null, new ms0.d(ms0.f.f306481d, mediaInfo, null), 3, null);
        return pc.b("202", new c7(mediaInfo, z16, z16 ? com.tencent.maas.instamovie.c.Background : com.tencent.maas.instamovie.c.None, this, str, new g7(System.currentTimeMillis(), onRecommendReady)), new f7(this), false);
    }

    public final Object o(MJTime mJTime, MJTimeRange mJTimeRange, Continuation continuation) {
        MJTime endTime;
        MJTime startTime;
        boolean zG = g();
        boolean zI = i();
        StringBuilder sb6 = new StringBuilder("startPlay, isPlaying: ");
        sb6.append(zG);
        sb6.append(" ready: ");
        sb6.append(zI);
        sb6.append(", startTime:");
        sb6.append(mJTime.toSeconds());
        sb6.append(", timeRangeForPlay:[");
        sb6.append((mJTimeRange == null || (startTime = mJTimeRange.getStartTime()) == null) ? null : new Double(startTime.toSeconds()));
        sb6.append(',');
        sb6.append((mJTimeRange == null || (endTime = mJTimeRange.getEndTime()) == null) ? null : new Double(endTime.toSeconds()));
        sb6.append("], playbackDuration:");
        sb6.append(this.f299793a.getPlaybackDuration());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        return (zG || !zI) ? Boolean.FALSE : pc.d("241", new h7(mJTimeRange, this, mJTime), continuation);
    }

    public final Object q(Continuation continuation) {
        if (this.f299793a.getCurrentState() == MJMovieSessionState.Initial) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "cur state is initial, no need to stop", null);
            return Boolean.TRUE;
        }
        boolean zG = g();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "stopPlay, isPlaying: " + zG, null);
        return zG ? pc.d("242", new i7(this), continuation) : Boolean.FALSE;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object r(boolean r5, boolean r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof ls0.j7
            if (r0 == 0) goto L13
            r0 = r7
            ls0.j7 r0 = (ls0.j7) r0
            int r1 = r0.f299722h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f299722h = r1
            goto L18
        L13:
            ls0.j7 r0 = new ls0.j7
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.f299720f
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f299722h
            r3 = 1
            if (r2 == 0) goto L37
            if (r2 != r3) goto L2f
            java.lang.Object r5 = r0.f299719e
            com.tencent.maas.instamovie.MJMovieOptions r5 = (com.tencent.maas.instamovie.MJMovieOptions) r5
            java.lang.Object r6 = r0.f299718d
            ls0.l7 r6 = (ls0.l7) r6
            kotlin.ResultKt.throwOnFailure(r7)
            goto L53
        L2f:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L37:
            kotlin.ResultKt.throwOnFailure(r7)
            com.tencent.maas.instamovie.MJMovieOptions r5 = r4.d(r5, r6)
            ls0.k7 r6 = new ls0.k7
            r6.<init>(r4, r5)
            r0.f299718d = r4
            r0.f299719e = r5
            r0.f299722h = r3
            java.lang.String r7 = "240"
            java.lang.Object r7 = ls0.pc.d(r7, r6, r0)
            if (r7 != r1) goto L52
            return r1
        L52:
            r6 = r4
        L53:
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            if (r7 == 0) goto L5d
            r6.f299795c = r5
        L5d:
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r7)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: ls0.l7.r(boolean, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
