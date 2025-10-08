package com.tencent.mm.plugin.sns.storage;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class y {

    /* renamed from: a, reason: collision with root package name */
    public String f156439a;

    /* renamed from: b, reason: collision with root package name */
    public String f156440b;

    /* renamed from: c, reason: collision with root package name */
    public String f156441c;

    /* renamed from: d, reason: collision with root package name */
    public int f156442d;

    public static y a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$WeAppInfo");
        String str2 = (String) map.get(str + ".appUserName");
        boolean z16 = x8.f182599a;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = (String) map.get(str + ".relativePagePath");
        if (str3 == null) {
            str3 = "";
        }
        String str4 = (String) map.get(str + ".appVersion");
        String str5 = str4 != null ? str4 : "";
        int iD1 = x8.D1((String) map.get(str + ".miniProgramType"), 0);
        if (TextUtils.isEmpty(str2)) {
            SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$WeAppInfo");
            return null;
        }
        y yVar = new y();
        yVar.f156439a = str2;
        yVar.f156440b = str3;
        yVar.f156441c = str5;
        yVar.f156442d = iD1;
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$WeAppInfo");
        return yVar;
    }
}
