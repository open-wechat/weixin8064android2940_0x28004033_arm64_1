package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class j0 {

    /* renamed from: a, reason: collision with root package name */
    public t64.u f308018a;

    /* renamed from: b, reason: collision with root package name */
    public final f0 f308019b;

    /* renamed from: c, reason: collision with root package name */
    public final x0 f308020c;

    /* renamed from: d, reason: collision with root package name */
    public q2 f308021d;

    /* renamed from: e, reason: collision with root package name */
    public String f308022e;

    public j0(t64.u downloader, f0 callback) {
        kotlin.jvm.internal.o.g(downloader, "downloader");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f308018a = downloader;
        this.f308019b = callback;
        this.f308020c = y0.b();
        this.f308022e = ((t64.k) this.f308018a).f361799u;
    }

    public static final /* synthetic */ f0 a(j0 j0Var) {
        SnsMethodCalculate.markStartTimeMs("access$getCallback$p", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
        f0 f0Var = j0Var.f308019b;
        SnsMethodCalculate.markEndTimeMs("access$getCallback$p", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
        return f0Var;
    }

    public final void b() {
        SnsMethodCalculate.markStartTimeMs("waitForComplete", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
        m2.j("MicroMsg.VideoResourceDownloaderDelegate", "waitForComplete", null);
        kotlinx.coroutines.l.d(this.f308020c, null, null, new h0(this, null), 3, null);
        SnsMethodCalculate.markEndTimeMs("waitForComplete", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
    }
}
