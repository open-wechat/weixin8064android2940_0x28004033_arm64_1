package rq0;

import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import java.util.Map;

/* loaded from: classes6.dex */
public final class u2 implements tq1.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c5 f348374a;

    public u2(c5 c5Var) {
        this.f348374a = c5Var;
    }

    @Override // tq1.a
    public final Map b(String str) {
        c5 c5Var = this.f348374a;
        pq0.a0 a0Var = c5Var.L3().f348262w;
        AudioCacheInfo audioCacheInfo = a0Var != null ? a0Var.E : null;
        RecordConfigProvider recordConfigProvider = c5Var.m4().f65266m;
        VideoCaptureReportInfo videoCaptureReportInfo = recordConfigProvider != null ? recordConfigProvider.I : null;
        oh5.l[] lVarArr = new oh5.l[6];
        lVarArr[0] = new oh5.l("finder_tab_context_id", videoCaptureReportInfo != null ? videoCaptureReportInfo.f146483n : null);
        lVarArr[1] = new oh5.l("finder_context_id", videoCaptureReportInfo != null ? videoCaptureReportInfo.f146482m : null);
        lVarArr[2] = new oh5.l("comment_scene", videoCaptureReportInfo != null ? Integer.valueOf(videoCaptureReportInfo.f146479g) : null);
        bv4.m mVarC = bv4.n0.c(w00.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        lVarArr[3] = new oh5.l("finder_post_sessionid", ((rj2.p) ((w00.e) mVarC)).Ka());
        lVarArr[4] = new oh5.l("songid", audioCacheInfo != null ? audioCacheInfo.b() : null);
        lVarArr[5] = new oh5.l("session_buffer", audioCacheInfo != null ? audioCacheInfo.D : null);
        return ph5.c1.j(lVarArr);
    }
}
