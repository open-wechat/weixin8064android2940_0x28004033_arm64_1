package it3;

import com.tencent.mm.plugin.magicbrush.v6;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import j23.t;

/* loaded from: classes8.dex */
public final class i implements v6 {

    /* renamed from: a, reason: collision with root package name */
    public static final i f272398a = new i();

    @Override // com.tencent.mm.plugin.magicbrush.v6
    public final t a(String instanceName) {
        SnsMethodCalculate.markStartTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureService$onCreate$1");
        kotlin.jvm.internal.o.g(instanceName, "instanceName");
        n nVar = new n(instanceName);
        SnsMethodCalculate.markEndTimeMs("invoke", "com.tencent.mm.plugin.sns.ad.magicbrush.MagicBrushSclSnsAdFeatureService$onCreate$1");
        return nVar;
    }
}
