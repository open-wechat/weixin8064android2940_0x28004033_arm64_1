package n04;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.j1;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;

/* loaded from: classes4.dex */
public final class g0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f308004d;

    /* renamed from: e, reason: collision with root package name */
    public /* synthetic */ Object f308005e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ j0 f308006f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g0(j0 j0Var, Continuation continuation) {
        super(2, continuation);
        this.f308006f = j0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        g0 g0Var = new g0(this.f308006f, continuation);
        g0Var.f308005e = obj;
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        return g0Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        Object objInvokeSuspend = ((g0) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        x0 x0Var;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f308004d;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            x0Var = (x0) this.f308005e;
        } else {
            if (i16 != 1) {
                IllegalStateException illegalStateException = new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
                throw illegalStateException;
            }
            x0Var = (x0) this.f308005e;
            ResultKt.throwOnFailure(obj);
        }
        while (y0.h(x0Var)) {
            j0 j0Var = this.f308006f;
            f0 f0VarA = j0.a(j0Var);
            SnsMethodCalculate.markStartTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            t64.u uVar = j0Var.f308018a;
            SnsMethodCalculate.markEndTimeMs("getDownloader", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate");
            f0VarA.onProgress(((t64.k) uVar).f361788j);
            this.f308005e = x0Var;
            this.f308004d = 1;
            if (j1.b(500L, this) == aVar) {
                SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
                return aVar;
            }
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ui.video.VideoResourceDownloaderDelegate$startProgressMonitor$1");
        return f0Var;
    }
}
