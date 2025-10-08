package ev3;

import android.view.View;
import com.tencent.mm.plugin.sns.ad.adxml.AdClickActionInfo;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes4.dex */
public final class o implements b {

    /* renamed from: a */
    public final /* synthetic */ u f224254a;

    public o(u uVar) {
        this.f224254a = uVar;
    }

    public void a(View view, int i16, b0 itemInfo) {
        SnsMethodCalculate.markStartTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mOnItemClickListener$1");
        kotlin.jvm.internal.o.g(itemInfo, "itemInfo");
        u uVar = this.f224254a;
        m2.j(uVar.j(), "onItemClick, pos=" + i16, null);
        AdClickActionInfo adClickActionInfoC = itemInfo.c();
        if (adClickActionInfoC == null) {
            SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mOnItemClickListener$1");
            return;
        }
        adClickActionInfoC.f152819a = 32;
        SnsMethodCalculate.markStartTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        au3.n nVar = uVar.f224264r;
        if (nVar != null) {
            SnsMethodCalculate.markStartTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            SnsInfo snsInfo = uVar.f224272z;
            SnsMethodCalculate.markEndTimeMs("access$getMSnsInfo$p", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
            nVar.p(adClickActionInfoC, snsInfo, i16);
        }
        SnsMethodCalculate.markStartTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        SnsMethodCalculate.markEndTimeMs("getAdClickActionHandler", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent");
        if (nVar != null) {
            nVar.k(view);
        }
        SnsMethodCalculate.markEndTimeMs("onItemClick", "com.tencent.mm.plugin.sns.ad.widget.adbrandtopic.AdBrandTopicComponent$mOnItemClickListener$1");
    }
}
