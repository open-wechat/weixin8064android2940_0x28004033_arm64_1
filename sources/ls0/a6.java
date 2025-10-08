package ls0;

import com.tencent.maas.instamovie.MJAsyncTaskInfo;
import com.tencent.maas.instamovie.MJExportSettings;
import com.tencent.maas.instamovie.MJMovieSession;
import com.tencent.maas.instamovie.base.MJError;
import com.tencent.maas.model.time.MJTimeRange;

/* loaded from: classes6.dex */
public final class a6 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f299430d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f299431e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MJExportSettings f299432f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ l7 f299433g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ b0 f299434h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ long f299435i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a6(String str, String str2, MJExportSettings mJExportSettings, l7 l7Var, b0 b0Var, long j16) {
        super(2);
        this.f299430d = str;
        this.f299431e = str2;
        this.f299432f = mJExportSettings;
        this.f299433g = l7Var;
        this.f299434h = b0Var;
        this.f299435i = j16;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        MJMovieSession.OnTaskProgress onProgress = (MJMovieSession.OnTaskProgress) obj;
        MJMovieSession.OnComplete onComplete = (MJMovieSession.OnComplete) obj2;
        kotlin.jvm.internal.o.g(onProgress, "onProgress");
        kotlin.jvm.internal.o.g(onComplete, "onComplete");
        StringBuilder sb6 = new StringBuilder("export to ");
        sb6.append(this.f299430d);
        sb6.append(", realPath: ");
        sb6.append(this.f299431e);
        sb6.append(", dimen:");
        MJExportSettings mJExportSettings = this.f299432f;
        sb6.append(mJExportSettings.getVideoDimensionLevel());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MaasMovieSessionManager", sb6.toString(), null);
        MJExportSettings mJExportSettings2 = this.f299432f;
        MJAsyncTaskInfo mJAsyncTaskInfoStartExporting = this.f299433g.f299793a.startExporting(this.f299431e, MJTimeRange.PositiveInfiniteTimeRange, mJExportSettings2, onProgress, new z5(mJExportSettings2, this.f299430d, this.f299434h, this.f299435i, onComplete));
        if ((mJAsyncTaskInfoStartExporting != null ? mJAsyncTaskInfoStartExporting.f29555a : null) != null) {
            ms0.f fVar = ms0.f.f306478a;
            MJError error = mJAsyncTaskInfoStartExporting.f29555a;
            kotlin.jvm.internal.o.f(error, "error");
            fVar.a(error);
            as0.a0 a0Var = as0.a0.f8839a;
            yf.c cVarA = yf.c.a(mJExportSettings.getVideoDimensionLevel());
            kotlin.jvm.internal.o.f(cVarA, "valueOf(...)");
            a0Var.b(cVarA);
        }
        return mJAsyncTaskInfoStartExporting;
    }
}
