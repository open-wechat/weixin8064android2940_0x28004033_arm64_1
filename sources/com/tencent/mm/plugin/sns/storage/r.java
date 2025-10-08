package com.tencent.mm.plugin.sns.storage;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.Serializable;
import java.util.Map;

/* loaded from: classes4.dex */
public class r implements Serializable {

    /* renamed from: d */
    public int f156371d;

    /* renamed from: e */
    public int f156372e;

    /* renamed from: f */
    public int f156373f;

    /* renamed from: g */
    public int f156374g;

    /* renamed from: h */
    public int f156375h;

    /* renamed from: i */
    public boolean f156376i;

    /* renamed from: m */
    public String f156377m;

    /* renamed from: n */
    public String f156378n;

    /* renamed from: o */
    public boolean f156379o;

    public static r a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdTwistInfo");
        if (map.containsKey(str)) {
            int iD1 = x8.D1((String) map.get(str + ".twistStartTime"), 0);
            int iD12 = x8.D1((String) map.get(str + ".twistEndTime"), 0);
            int iD13 = x8.D1((String) map.get(str + ".twistDegree"), 0);
            int iD14 = x8.D1((String) map.get(str + ".coverStartTime"), 0);
            int iD15 = x8.D1((String) map.get(str + ".coverEndTime"), 0);
            if (iD14 == 0) {
                iD14 = iD1;
            }
            if (iD15 == 0) {
                iD15 = iD12;
            }
            if (iD1 >= 0 && iD12 > iD1 && iD15 >= iD14 && iD14 >= iD1 && iD15 <= iD12 && iD13 > 0) {
                int iD16 = x8.D1((String) map.get(str + ".isClockwise"), 0);
                int iD17 = x8.D1((String) map.get(str + ".showSimpleTransition"), 0);
                String str2 = (String) map.get(str + ".title");
                if (str2 == null) {
                    str2 = "";
                }
                String str3 = (String) map.get(str + ".desc");
                String str4 = str3 != null ? str3 : "";
                r rVar = new r();
                rVar.f156371d = iD1;
                rVar.f156372e = iD12;
                rVar.f156373f = iD14;
                rVar.f156374g = iD15;
                rVar.f156375h = iD13;
                rVar.f156377m = str2;
                rVar.f156378n = str4;
                rVar.f156376i = iD16 == 1;
                rVar.f156379o = iD17 == 1;
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdTwistInfo");
                return rVar;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.storage.ADXml$AdTwistInfo");
        return null;
    }

    public String toString() {
        SnsMethodCalculate.markStartTimeMs("toString", "com.tencent.mm.plugin.sns.storage.ADXml$AdTwistInfo");
        String str = "{twistStartTime=" + this.f156371d + ", twistEndTime=" + this.f156372e + ", coverStartTime=" + this.f156373f + ", coverEndTime=" + this.f156374g + ", maxDegree=" + this.f156375h + ", isClockWise=" + this.f156376i + ", title='" + this.f156377m + "', desc='" + this.f156378n + "'}";
        SnsMethodCalculate.markEndTimeMs("toString", "com.tencent.mm.plugin.sns.storage.ADXml$AdTwistInfo");
        return str;
    }
}
