package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes4.dex */
public final class g3 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205766d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g3(ut3.b bVar) {
        super(1);
        this.f205766d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice$onServerRun$1");
        int iIntValue = ((Number) obj).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice$onServerRun$1");
        ut3.b bVar = this.f205766d;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, iIntValue);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice$onServerRun$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.SubscribeFinderLivingNotice$onServerRun$1");
        return f0Var;
    }
}
