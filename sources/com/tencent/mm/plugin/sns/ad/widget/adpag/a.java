package com.tencent.mm.plugin.sns.ad.widget.adpag;

import bv3.b0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;
import wk5.h0;

/* loaded from: classes4.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public int f153561a;

    /* renamed from: b, reason: collision with root package name */
    public int f153562b;

    /* renamed from: c, reason: collision with root package name */
    public int f153563c;

    /* renamed from: d, reason: collision with root package name */
    public z f153564d;

    public static final a a(Map values, String prefKey) {
        Long lH;
        Integer numG;
        Integer numG2;
        Integer numG3;
        Integer numG4;
        Integer numG5;
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdBarPAGContainerInfo");
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdBarPAGContainerInfo$Companion");
        kotlin.jvm.internal.o.g(values, "values");
        kotlin.jvm.internal.o.g(prefKey, "prefKey");
        a aVar = null;
        aVar = null;
        zVar = null;
        z zVar = null;
        if (b0.c(values) || x8.K0(prefKey) || !values.containsKey(prefKey)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdBarPAGContainerInfo$Companion");
        } else {
            a aVar2 = new a();
            String str = (String) values.get(prefKey.concat(".containerWidth"));
            int iIntValue = 0;
            aVar2.f153561a = (str == null || (numG5 = h0.g(str)) == null) ? 0 : numG5.intValue();
            String str2 = (String) values.get(prefKey.concat(".containerHeight"));
            aVar2.f153562b = (str2 == null || (numG4 = h0.g(str2)) == null) ? 0 : numG4.intValue();
            String str3 = (String) values.get(prefKey.concat(".bottomOffset"));
            aVar2.f153563c = (str3 == null || (numG3 = h0.g(str3)) == null) ? 0 : numG3.intValue();
            int i16 = z.f153610h;
            String prefKey2 = prefKey.concat(".animationPag");
            SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AnimationPagInfo$Companion");
            kotlin.jvm.internal.o.g(prefKey2, "prefKey");
            if (b0.c(values) || x8.K0(prefKey2) || !values.containsKey(prefKey2)) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AnimationPagInfo$Companion");
            } else {
                zVar = new z();
                String str4 = (String) values.get(prefKey2.concat(".pagThumbUrl"));
                if (str4 == null) {
                    str4 = "";
                }
                zVar.g(str4);
                String str5 = (String) values.get(prefKey2.concat(".pagUrl"));
                if (str5 == null) {
                    str5 = "";
                }
                zVar.h(str5);
                String str6 = (String) values.get(prefKey2.concat(".pagMD5"));
                zVar.f(str6 != null ? str6 : "");
                String str7 = (String) values.get(prefKey2.concat(".width"));
                zVar.i((str7 == null || (numG2 = h0.g(str7)) == null) ? 0 : numG2.intValue());
                String str8 = (String) values.get(prefKey2.concat(".height"));
                if (str8 != null && (numG = h0.g(str8)) != null) {
                    iIntValue = numG.intValue();
                }
                zVar.e(iIntValue);
                String str9 = (String) values.get(prefKey2.concat(".startDelayTime"));
                long jLongValue = (str9 == null || (lH = h0.h(str9)) == null) ? 2000L : lH.longValue();
                SnsMethodCalculate.markStartTimeMs("setStartDelayTime", "com.tencent.mm.plugin.sns.ad.widget.adpag.AnimationPagInfo");
                zVar.f153611g = jLongValue;
                SnsMethodCalculate.markEndTimeMs("setStartDelayTime", "com.tencent.mm.plugin.sns.ad.widget.adpag.AnimationPagInfo");
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AnimationPagInfo$Companion");
            }
            aVar2.f153564d = zVar;
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdBarPAGContainerInfo$Companion");
            aVar = aVar2;
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.widget.adpag.AdBarPAGContainerInfo");
        return aVar;
    }
}
