package ls0;

import com.tencent.maas.instamovie.MJExportSettings;
import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;

/* loaded from: classes6.dex */
public final class z5 implements MJMovieSession.OnExportComplete {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MJExportSettings f300208a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f300209b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ b0 f300210c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ long f300211d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MJMovieSession.OnComplete f300212e;

    public z5(MJExportSettings mJExportSettings, String str, b0 b0Var, long j16, MJMovieSession.OnComplete onComplete) {
        this.f300208a = mJExportSettings;
        this.f300209b = str;
        this.f300210c = b0Var;
        this.f300211d = j16;
        this.f300212e = onComplete;
    }

    @Override // com.tencent.maas.instamovie.MJMovieSession.OnExportComplete
    public final void onExportComplete(String str, MJError mJError) {
        if (mJError != null) {
            ms0.f.f306478a.a(mJError);
            if (mJError.f29625ec == MJError.MaasEC.VideoEncodeFailed) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MaasMovieSessionManager", "export encode error, mark", null);
                as0.a0 a0Var = as0.a0.f8839a;
                yf.c cVarA = yf.c.a(this.f300208a.getVideoDimensionLevel());
                kotlin.jvm.internal.o.f(cVarA, "valueOf(...)");
                a0Var.b(cVarA);
            }
        } else {
            ms0.f fVar = ms0.f.f306478a;
            String videoPath = this.f300209b;
            kotlin.jvm.internal.o.g(videoPath, "videoPath");
            ms0.f.f306481d = kotlinx.coroutines.l.d(ms0.f.f306479b, null, null, new ms0.c(ms0.f.f306481d, videoPath, null), 3, null);
        }
        if (!com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            kotlin.jvm.internal.o.d(str);
            b0 b0Var = this.f300210c;
            b0Var.getClass();
            b0Var.f299446b = str;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", "onExportComplete: " + str, null);
        ms0.f fVar2 = ms0.f.f306478a;
        ms0.f.f306480c.f56080r = System.currentTimeMillis() - this.f300211d;
        this.f300212e.onComplete(mJError);
    }
}
