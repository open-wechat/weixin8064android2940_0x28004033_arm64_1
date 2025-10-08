package xv3;

import com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import pw3.x0;

/* loaded from: classes4.dex */
public final class c implements e {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ CommonShakeLogic f427894a;

    public c(CommonShakeLogic commonShakeLogic) {
        this.f427894a = commonShakeLogic;
    }

    @Override // xv3.e
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$mInnerShakeListener$1");
        m2.e("CommonShakeLogic", "onShake, hash=" + hashCode(), null);
        x0.H0(new long[]{0, 80});
        SnsMethodCalculate.markStartTimeMs("access$getMOnShakeListener$p", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        CommonShakeLogic commonShakeLogic = this.f427894a;
        e eVar = commonShakeLogic.f154074h;
        SnsMethodCalculate.markEndTimeMs("access$getMOnShakeListener$p", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        if (eVar != null) {
            eVar.a();
        }
        SnsMethodCalculate.markStartTimeMs("access$setMIsShakeSuccessOnce$p", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        commonShakeLogic.f154083t = true;
        SnsMethodCalculate.markEndTimeMs("access$setMIsShakeSuccessOnce$p", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        SnsMethodCalculate.markStartTimeMs("access$reportShakeResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        commonShakeLogic.k(1);
        SnsMethodCalculate.markEndTimeMs("access$reportShakeResult", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic");
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ad.widget.shakead.bidding.CommonShakeLogic$mInnerShakeListener$1");
    }
}
