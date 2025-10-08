package fs4;

import com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct;

/* loaded from: classes14.dex */
public final class y implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f233303d;

    public y(String str) {
        this.f233303d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        VideoSendReporterStruct videoSendReporterStructB = d0.b(d0Var, d0.c(d0Var, this.f233303d));
        videoSendReporterStructB.f58702k = 5L;
        videoSendReporterStructB.k();
    }
}
