package com.tencent.mm.plugin.sns.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class u0 {

    /* renamed from: a, reason: collision with root package name */
    public String f156405a;

    /* renamed from: b, reason: collision with root package name */
    public String f156406b;

    /* renamed from: c, reason: collision with root package name */
    public String f156407c;

    public static u0 a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdSellingPointInfo");
        if (bv3.b0.c(map) || TextUtils.isEmpty(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdSellingPointInfo");
            return null;
        }
        if (!map.containsKey(str)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdSellingPointInfo");
            return null;
        }
        try {
            u0 u0Var = new u0();
            String str2 = (String) map.get(str + ".title");
            boolean z16 = x8.f182599a;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            u0Var.f156405a = str2;
            String str4 = (String) map.get(str + ".description");
            if (str4 == null) {
                str4 = "";
            }
            u0Var.f156406b = str4;
            String str5 = (String) map.get(str + ".iconUrl");
            if (str5 != null) {
                str3 = str5;
            }
            u0Var.f156407c = str3;
            if (x8.K0(u0Var.f156406b)) {
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdSellingPointInfo");
                return null;
            }
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdSellingPointInfo");
            return u0Var;
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.AdSellingPointInfo");
            return null;
        }
    }
}
