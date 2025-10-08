package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.CancellationException;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class h0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f308010d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j0 f308011e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h0(j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f308011e = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
        h0 h0Var = new h0(this.f308011e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
        return h0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
        Object objInvokeSuspend = ((h0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308010d;
        oh5.f0 f0Var = oh5.f0.f319900a;
        j0 j0Var = this.f308011e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                j0Var.getClass();
                SnsMethodCalculate.markStartTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                t64.u uVar = j0Var.f308018a;
                SnsMethodCalculate.markEndTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
                this.f308010d = 1;
                if (((t64.k) uVar).c(this) == aVar) {
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
                    throw illegalStateException;
                }
                ResultKt.throwOnFailure(obj);
            }
            m2.j("MicroMsg.VideoResourceDownloaderDelegate", "video is downloaded completely", null);
            j0.a(j0Var).d();
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
            return f0Var;
        } catch (CancellationException unused) {
            m2.s("MicroMsg.VideoResourceDownloaderDelegate", "waitForComplete job is canceled", null);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
            return f0Var;
        } catch (Exception e16) {
            m2.n("MicroMsg.VideoResourceDownloaderDelegate", e16, "waitForComplete", new Object[0]);
            j0.a(j0Var).a(e16);
            SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$waitForComplete$1");
            return f0Var;
        }
    }
}
