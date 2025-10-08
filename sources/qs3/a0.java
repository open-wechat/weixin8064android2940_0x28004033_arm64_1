package qs3;

import com.tencent.mm.modelbase.s1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import rg0.j1;

/* loaded from: classes4.dex */
public final class a0 {

    /* renamed from: a, reason: collision with root package name */
    public static final a0 f339527a = new a0();

    public final void a(String uxInfo, int i16, String adExtInfo, String canvasDynamicInfo, long j16, di5.a aVar, di5.a aVar2) {
        SnsMethodCalculate.markStartTimeMs("doAntiCheating", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghAntiCheatingUtil");
        kotlin.jvm.internal.o.g(uxInfo, "uxInfo");
        kotlin.jvm.internal.o.g(adExtInfo, "adExtInfo");
        kotlin.jvm.internal.o.g(canvasDynamicInfo, "canvasDynamicInfo");
        vx3.a aVar3 = new vx3.a("", "", uxInfo, i16, adExtInfo, canvasDynamicInfo, j16);
        s1 s1VarD = j1.d();
        if (s1VarD != null) {
            s1VarD.a(4679, new z(aVar, aVar2));
            s1VarD.g(aVar3);
        } else {
            m2.e("SnsAd.VangoghAntiAbuseUtil", "the scene queue is null!!!!", null);
        }
        SnsMethodCalculate.markEndTimeMs("doAntiCheating", "com.tencent.mm.plugin.sns.ad.landingpage.dynamic.VangoghAntiCheatingUtil");
    }
}
