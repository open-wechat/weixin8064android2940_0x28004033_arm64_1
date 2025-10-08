package mt3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.xv;

/* loaded from: classes4.dex */
public final class e extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ot3.b f306667d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ cr3.a f306668e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f306669f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ot3.b bVar, cr3.a aVar, String str, Continuation continuation) {
        super(2, continuation);
        this.f306667d = bVar;
        this.f306668e = aVar;
        this.f306669f = str;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("create", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        e eVar = new e(this.f306667d, this.f306668e, this.f306669f, continuation);
        SnsMethodCalculate.markEndTimeMs("create", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        return eVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        Object objInvokeSuspend = ((e) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        return objInvokeSuspend;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        b bVar;
        SnsMethodCalculate.markStartTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        ot3.b bVar2 = this.f306667d;
        if ((bVar2 != null && bVar2.a() == 0) && bVar2.b() == 0 && bVar2.c() != null) {
            cr3.b bVar3 = cr3.k.f205599h;
            cr3.a adCheckDownloadAppInfo = this.f306668e;
            kotlin.jvm.internal.o.f(adCheckDownloadAppInfo, "$adCheckDownloadAppInfo");
            bVar3.f(adCheckDownloadAppInfo, (xv) bVar2.c());
            boolean zC = bVar3.c(adCheckDownloadAppInfo);
            String str = this.f306669f;
            bVar = !zC ? new b(str, false, adCheckDownloadAppInfo) : new b(str, true, adCheckDownloadAppInfo);
        } else {
            bVar = new b(this.f306669f, false, null, 4, null);
        }
        SnsMethodCalculate.markEndTimeMs("invokeSuspend", "com.tencent.mm.plugin.sns.ad.model.AdComplianceModelManager$fetchModelBySnsInfo$2$result$1");
        return bVar;
    }
}
