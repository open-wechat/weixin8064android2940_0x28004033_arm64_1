package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class m0 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205799d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(ut3.b bVar) {
        super(2);
        this.f205799d = bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone$onServerRun$1");
        int iIntValue = ((Number) obj).intValue();
        String phoneNumber = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone$onServerRun$1");
        kotlin.jvm.internal.o.g(phoneNumber, "phoneNumber");
        ut3.b bVar = this.f205799d;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("error", iIntValue);
            bundle.putString("phone", phoneNumber);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone$onServerRun$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.MakeSmartPhone$onServerRun$1");
        return f0Var;
    }
}
