package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import gl.d4;

/* loaded from: classes4.dex */
public final class o extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205804d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o(ut3.b bVar) {
        super(2);
        this.f205804d = bVar;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$onServerRun$1");
        int iIntValue = ((Number) obj).intValue();
        String rspUsername = (String) obj2;
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$onServerRun$1");
        kotlin.jvm.internal.o.g(rspUsername, "rspUsername");
        ut3.b bVar = this.f205804d;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putInt("error", iIntValue);
            bundle.putString(d4.COL_USERNAME, rspUsername);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$onServerRun$1");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowBrandUser$onServerRun$1");
        return f0Var;
    }
}
