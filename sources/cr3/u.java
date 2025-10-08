package cr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.widget.dialog.r3;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.x0;

/* loaded from: classes4.dex */
public final class u extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pw3.c f205626d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205627e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ f0 f205628f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f205629g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f205630h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(pw3.c cVar, DownloadHelper downloadHelper, f0 f0Var, int i16, int i17, Continuation continuation) {
        super(2, continuation);
        this.f205626d = cVar;
        this.f205627e = downloadHelper;
        this.f205628f = f0Var;
        this.f205629g = i16;
        this.f205630h = i17;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        u uVar = new u(this.f205626d, this.f205627e, this.f205628f, this.f205629g, this.f205630h, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        return uVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        Object objInvokeSuspend = ((u) create((x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        long jCurrentTimeMillis = System.currentTimeMillis();
        pw3.c cVar = this.f205626d;
        nr3.z.o(cVar);
        DownloadHelper downloadHelper = this.f205627e;
        lr3.j jVarC = DownloadHelper.c(downloadHelper);
        f0 f0Var = this.f205628f;
        jVarC.s(f0Var.f292775d, this.f205629g);
        oh5.f0 f0Var2 = null;
        lr3.j.p(DownloadHelper.c(downloadHelper), new Integer(f0Var.f292775d), null, 2, null);
        cVar.f331395i = (int) (System.currentTimeMillis() - jCurrentTimeMillis);
        nr3.z.p(cVar);
        m.c(this.f205630h, 5, DownloadHelper.e(downloadHelper), null, 8, null);
        r3 r3VarK = downloadHelper.k();
        if (r3VarK != null) {
            r3VarK.dismiss();
            f0Var2 = oh5.f0.f319900a;
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$doExternalClick$1$3$3");
        return f0Var2;
    }
}
