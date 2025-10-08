package ry3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ i f350706d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(i iVar) {
        super(1);
        this.f350706d = iVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        oh5.f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1$onPreDraw$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1$onPreDraw$1");
        SnsMethodCalculate.markStartTimeMs("access$getMAdDownloadHelper$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        i iVar = this.f350706d;
        cr3.k kVar = iVar.B;
        SnsMethodCalculate.markEndTimeMs("access$getMAdDownloadHelper$p", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
        if (kVar != null) {
            Activity activityP = iVar.p();
            SnsMethodCalculate.markStartTimeMs("getMSnsInfo", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            SnsMethodCalculate.markEndTimeMs("getMSnsInfo", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem");
            kVar.g(activityP, iVar.f350713q, iIntValue);
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1$onPreDraw$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ui.detail.item.AdCombineGridDetailItem$refreshView$2$bindComponentModel$1$onPreDraw$1");
        return f0Var;
    }
}
