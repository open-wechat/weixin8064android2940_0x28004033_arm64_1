package cs3;

import android.os.Bundle;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public final class s extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ut3.b f205835d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(ut3.b bVar) {
        super(1);
        this.f205835d = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser$onServerRun$2");
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser$onServerRun$2");
        ut3.b bVar = this.f205835d;
        if (bVar != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("followed", zBooleanValue);
            bundle.putInt("error", 0);
            ((vt3.b) bVar).e(bundle);
        }
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser$onServerRun$2");
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.jsapi.adapter.impl.FollowFinderUser$onServerRun$2");
        return f0Var;
    }
}
