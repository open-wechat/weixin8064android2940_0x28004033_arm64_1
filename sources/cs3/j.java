package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class j extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205780d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(ut3.b bVar) {
        super(3);
        this.f205780d = bVar;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon$onServerRun$1");
        int iIntValue = ((Number) obj).intValue();
        int iIntValue2 = ((Number) obj2).intValue();
        String msg = (String) obj3;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon$onServerRun$1");
        kotlin.jvm.internal.o.g(msg, "msg");
        ut3.b bVar = this.f205780d;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("error", iIntValue);
            bundle.putInt("ret", iIntValue2);
            bundle.putString("msg", msg);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon$onServerRun$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.DrawCoupon$onServerRun$1");
        return f0Var;
    }
}
