package cr3;

import com.tencent.mm.plugin.sns.ad.download.DownloadHelper;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes4.dex */
public final class p extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f205616d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ DownloadHelper f205617e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p(String str, DownloadHelper downloadHelper, Continuation continuation) {
        super(2, continuation);
        this.f205616d = str;
        this.f205617e = downloadHelper;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        p pVar = new p(this.f205616d, this.f205617e, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        return pVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        p pVar = (p) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        pVar.invokeSuspend(f0Var);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        mx3.k.g().x(this.f205616d, DownloadHelper.d(this.f205617e));
        f0 f0Var = f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.download.DownloadHelper$deleteDownloadingApk$1");
        return f0Var;
    }
}
