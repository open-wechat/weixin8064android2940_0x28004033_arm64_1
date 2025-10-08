package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.tmassistantsdk.openSDK.OpenSDKTool4Assistant;

/* loaded from: classes4.dex */
public final class x1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205863d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f205864e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x1(ut3.b bVar, String str) {
        super(2);
        this.f205863d = bVar;
        this.f205864e = str;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState$onServerRun$1");
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState$onServerRun$1");
        ut3.b bVar = this.f205863d;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt(OpenSDKTool4Assistant.EXTRA_ERROR_CODE, iIntValue);
            bundle.putInt("state", iIntValue2);
            bundle.putString("hbCoverId", this.f205864e);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState$onServerRun$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.QueryHbCoverState$onServerRun$1");
        return f0Var;
    }
}
