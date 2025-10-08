package fs4;

import com.tencent.mm.autogen.mmdata.rpt.VideoSendReporterStruct;

/* loaded from: classes14.dex */
public final class b0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f233182d;

    /* renamed from: e */
    public final /* synthetic */ String f233183e;

    /* renamed from: f */
    public final /* synthetic */ long f233184f;

    /* renamed from: g */
    public final /* synthetic */ long f233185g;

    /* renamed from: h */
    public final /* synthetic */ long f233186h;

    /* renamed from: i */
    public final /* synthetic */ boolean f233187i;

    /* renamed from: m */
    public final /* synthetic */ long f233188m;

    public b0(String str, String str2, long j16, long j17, long j18, boolean z16, long j19) {
        this.f233182d = str;
        this.f233183e = str2;
        this.f233184f = j16;
        this.f233185g = j17;
        this.f233186h = j18;
        this.f233187i = z16;
        this.f233188m = j19;
    }

    @Override // java.lang.Runnable
    public final void run() {
        d0 d0Var = d0.f233201a;
        VideoSendReporterStruct videoSendReporterStructC = d0.c(d0Var, this.f233182d);
        videoSendReporterStructC.f58698g = videoSendReporterStructC.b("ToUsername", this.f233183e, true);
        videoSendReporterStructC.f58699h = this.f233184f;
        videoSendReporterStructC.f58701j = this.f233185g;
        videoSendReporterStructC.f58700i = this.f233186h;
        videoSendReporterStructC.f58697f = this.f233187i ? 1L : 2L;
        videoSendReporterStructC.f58696e = this.f233188m;
        VideoSendReporterStruct videoSendReporterStructB = d0.b(d0Var, videoSendReporterStructC);
        videoSendReporterStructB.f58702k = 1L;
        videoSendReporterStructB.k();
    }
}
