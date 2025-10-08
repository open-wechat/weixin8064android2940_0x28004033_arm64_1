package qs3;

import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.u2;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f339525a = new a();

    /* renamed from: b, reason: collision with root package name */
    public static final u2 f339526b = new u2(5);

    public final SnsInfo a(String id6) {
        SnsMethodCalculate.markStartTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicAdSnsInfoLoader");
        kotlin.jvm.internal.o.g(id6, "id");
        long jN = r2.n(id6);
        SnsMethodCalculate.markStartTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicAdSnsInfoLoader");
        u2 u2Var = f339526b;
        SnsInfo snsInfoG1 = (SnsInfo) u2Var.get(Long.valueOf(jN));
        if (snsInfoG1 == null && (snsInfoG1 = l4.ic().g1(String.valueOf(jN))) != null) {
            u2Var.put(Long.valueOf(jN), snsInfoG1);
        }
        SnsMethodCalculate.markEndTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicAdSnsInfoLoader");
        SnsMethodCalculate.markEndTimeMs("snsInfo", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.DynamicAdSnsInfoLoader");
        return snsInfoG1;
    }
}
