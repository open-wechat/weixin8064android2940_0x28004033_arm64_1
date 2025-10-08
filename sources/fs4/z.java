package fs4;

import aw0.b3;
import aw0.t2;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;
import p53.t0;
import sn0.f0;
import sn0.g0;

/* loaded from: classes14.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233304d;

    public z(String str) {
        this.f233304d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        String str = this.f233304d;
        VideoSendReporterStruct videoSendReporterStructC = d0.c(d0Var, str);
        VideoSendReporterStruct videoSendReporterStructB = d0.b(d0Var, videoSendReporterStructC);
        videoSendReporterStructB.f58702k = 4L;
        if (!x8.K0(videoSendReporterStructB.f58698g)) {
            videoSendReporterStructB.k();
            return;
        }
        t2 t2VarG = b3.g(str);
        if (t2VarG == null) {
            return;
        }
        f0 f0Var = g0.U0;
        i8 i8VarK = f0Var.k(t2VarG.f9981r, t2VarG.f9977n);
        if (i8VarK == null) {
            i8VarK = f0Var.n(t2VarG.h(), t2VarG.f9977n);
        }
        videoSendReporterStructC.f58698g = videoSendReporterStructC.b("ToUsername", t2VarG.h(), true);
        videoSendReporterStructC.f58699h = t2VarG.f9976m * 1000;
        bv4.m mVarC = n0.c(t0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        videoSendReporterStructC.f58701j = w6.l(t0.G5((t0) mVarC, i8VarK, v55.w.f378991s, this.f233304d, false, 8, null));
        videoSendReporterStructC.f58700i = w6.l(t2VarG.f());
        videoSendReporterStructC.f58697f = t2VarG.S != null ? 1L : 2L;
        videoSendReporterStructB.f58698g = videoSendReporterStructB.b("ToUsername", videoSendReporterStructC.f58698g, true);
        videoSendReporterStructB.f58699h = videoSendReporterStructC.f58699h;
        videoSendReporterStructB.f58701j = videoSendReporterStructC.f58701j;
        videoSendReporterStructB.f58700i = videoSendReporterStructC.f58700i;
        videoSendReporterStructB.f58697f = videoSendReporterStructC.f58697f;
        videoSendReporterStructB.k();
    }
}
