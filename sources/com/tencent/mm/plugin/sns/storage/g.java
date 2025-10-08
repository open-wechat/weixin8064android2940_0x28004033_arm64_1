package com.tencent.mm.plugin.sns.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class g {

    /* renamed from: a, reason: collision with root package name */
    public String f156258a;

    /* renamed from: b, reason: collision with root package name */
    public String f156259b;

    /* renamed from: c, reason: collision with root package name */
    public String f156260c;

    public static g a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$ADFinderInfo");
        String str2 = (String) map.get(str + ".objectNonceId");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(str + ".finderUsername");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get(str + ".exportId");
        String str5 = str4 != null ? str4 : "";
        if (TextUtils.isEmpty(str5) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$ADFinderInfo");
            return null;
        }
        g gVar = new g();
        gVar.f156258a = str2;
        gVar.f156259b = str3;
        gVar.f156260c = str5;
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$ADFinderInfo");
        return gVar;
    }
}
