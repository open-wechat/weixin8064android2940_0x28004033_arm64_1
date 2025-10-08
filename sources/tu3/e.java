package tu3;

import android.app.Activity;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import oh5.f0;

/* loaded from: classes4.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f367039d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(k kVar) {
        super(1);
        this.f367039d = kVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        f0 f0Var;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1$onPreDraw$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1$onPreDraw$1");
        SnsMethodCalculate.markStartTimeMs("access$getMAdDownloadHelper$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        k kVar = this.f367039d;
        cr3.k kVar2 = kVar.C;
        SnsMethodCalculate.markEndTimeMs("access$getMAdDownloadHelper$p", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
        if (kVar2 != null) {
            Activity activityG = k.G(kVar);
            SnsMethodCalculate.markStartTimeMs("getMSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            SnsInfo snsInfo = kVar.f367049u;
            SnsMethodCalculate.markEndTimeMs("getMSnsInfo", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem");
            kVar2.g(activityG, snsInfo, iIntValue);
            f0Var = f0.f319900a;
        } else {
            f0Var = null;
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1$onPreDraw$1");
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.timeline.item.combinegrid.AdCombineGridCardItem$fillItem$4$bindComponentModel$1$onPreDraw$1");
        return f0Var;
    }
}
