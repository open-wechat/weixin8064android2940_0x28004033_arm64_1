package n04;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class i0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public Object f308013d;

    /* renamed from: e, reason: collision with root package name */
    public int f308014e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f308015f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ j0 f308016g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i0(kotlin.jvm.internal.h0 h0Var, j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f308015f = h0Var;
        this.f308016g = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
        i0 i0Var = new i0(this.f308015f, this.f308016g, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
        return i0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
        Object objInvokeSuspend = ((i0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        kotlin.jvm.internal.h0 h0Var;
        String str;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308014e;
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0 j0Var = this.f308016g;
        kotlin.jvm.internal.h0 h0Var2 = this.f308015f;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                j0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                t64.u uVar = j0Var.f308018a;
                SnsMethodCalculate.markEndTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                this.f308013d = h0Var2;
                this.f308014e = 1;
                obj = ((t64.k) uVar).d(this);
                if (obj == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
                    return aVar;
                }
                h0Var = h0Var2;
            } else {
                if (i16 != 1) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
                    throw illegalStateException;
                }
                h0Var = (kotlin.jvm.internal.h0) this.f308013d;
                ResultKt.throwOnFailure(obj);
            }
            h0Var.f292782d = obj;
            CdnLogic.VideoInfo videoInfo = (CdnLogic.VideoInfo) h0Var2.f292782d;
            if (videoInfo == null || (str = videoInfo.svrFlag) == null) {
                SnsMethodCalculate.markStartTimeMs("access$getDownloadFlag$p", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                String str2 = j0Var.f308022e;
                SnsMethodCalculate.markEndTimeMs("access$getDownloadFlag$p", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                str = str2;
            }
            SnsMethodCalculate.markStartTimeMs("access$setDownloadFlag$p", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            j0Var.f308022e = str;
            SnsMethodCalculate.markEndTimeMs("access$setDownloadFlag$p", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            StringBuilder sb6 = new StringBuilder("try update downloadFlag to ");
            CdnLogic.VideoInfo videoInfo2 = (CdnLogic.VideoInfo) h0Var2.f292782d;
            sb6.append(videoInfo2 != null ? videoInfo2.svrFlag : null);
            m2.j("MicroMsg.VideoResourceDownloaderDelegate", sb6.toString(), null);
            m2.j("MicroMsg.VideoResourceDownloaderDelegate", "onMoovReady", null);
            j0.a(j0Var).b((CdnLogic.VideoInfo) h0Var2.f292782d);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
            return f0Var;
        } catch (CancellationException unused) {
            m2.s("MicroMsg.VideoResourceDownloaderDelegate", "waitForMoovReady job is canceled", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
            return f0Var;
        } catch (Exception e16) {
            m2.n("MicroMsg.VideoResourceDownloaderDelegate", e16, "waitForMoovReady", new Object[0]);
            j0.a(j0Var).a(e16);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForMoovReady$1");
            return f0Var;
        }
    }
}
