package vz3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import wv3.x;

/* loaded from: classes4.dex */
public class p implements x {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f387577a;

    public p(r rVar) {
        this.f387577a = rVar;
    }

    @Override // wv3.x
    public void a() {
        SnsMethodCalculate.markStartTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness$1");
        r rVar = this.f387577a;
        if (rVar.f387546i == null) {
            m2.e("ShakeAdBusiness", "onShake, mSnsInfo==null", null);
            SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness$1");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("ad_no_click_anim", true);
        rVar.r(bundle);
        rVar.l();
        rVar.k(36);
        SnsMethodCalculate.markEndTimeMs("onShake", "com.tencent.mm.plugin.sns.ui.item.fullcard.business.ShakeAdBusiness$1");
    }
}
