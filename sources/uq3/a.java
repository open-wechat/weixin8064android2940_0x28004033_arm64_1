package uq3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.Map;

/* loaded from: classes4.dex */
public class a {

    /* renamed from: a, reason: collision with root package name */
    public long f374827a;

    /* renamed from: b, reason: collision with root package name */
    public String f374828b;

    /* renamed from: c, reason: collision with root package name */
    public String f374829c;

    /* renamed from: d, reason: collision with root package name */
    public String f374830d;

    /* renamed from: e, reason: collision with root package name */
    public String f374831e;

    /* renamed from: f, reason: collision with root package name */
    public String f374832f;

    /* renamed from: g, reason: collision with root package name */
    public String f374833g;

    /* renamed from: h, reason: collision with root package name */
    public String f374834h;

    /* renamed from: i, reason: collision with root package name */
    public String f374835i;

    /* renamed from: j, reason: collision with root package name */
    public String f374836j;

    /* renamed from: k, reason: collision with root package name */
    public String f374837k;

    /* renamed from: l, reason: collision with root package name */
    public String f374838l;

    /* renamed from: m, reason: collision with root package name */
    public String f374839m;

    /* renamed from: n, reason: collision with root package name */
    public long f374840n;

    /* renamed from: o, reason: collision with root package name */
    public String f374841o;

    /* renamed from: p, reason: collision with root package name */
    public int f374842p;

    /* renamed from: q, reason: collision with root package name */
    public String f374843q;

    /* renamed from: r, reason: collision with root package name */
    public String f374844r;

    public static a a(Map map, String str) {
        SnsMethodCalculate.markStartTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAppointmentInfo");
        if (map != null) {
            try {
                if (map.containsKey(str)) {
                    a aVar = new a();
                    aVar.f374827a = x8.E1((String) map.get(str + ".appointmentId"));
                    String str2 = (String) map.get(str + ".btnTitleAfterAppointment");
                    String str3 = "";
                    if (str2 == null) {
                        str2 = "";
                    }
                    aVar.f374835i = str2;
                    String str4 = (String) map.get(str + ".nickname");
                    if (str4 == null) {
                        str4 = "";
                    }
                    aVar.f374828b = str4;
                    String str5 = (String) map.get(str + ".headImageUrl");
                    if (str5 == null) {
                        str5 = "";
                    }
                    aVar.f374829c = str5;
                    String str6 = (String) map.get(str + ".title");
                    if (str6 == null) {
                        str6 = "";
                    }
                    aVar.f374830d = str6;
                    String str7 = (String) map.get(str + ".content");
                    if (str7 == null) {
                        str7 = "";
                    }
                    aVar.f374831e = str7;
                    String str8 = (String) map.get(str + ".extraContent");
                    if (str8 == null) {
                        str8 = "";
                    }
                    aVar.f374832f = str8;
                    String str9 = (String) map.get(str + ".submitBtnTitle");
                    if (str9 == null) {
                        str9 = "";
                    }
                    aVar.f374833g = str9;
                    String str10 = (String) map.get(str + ".cancelBtnTitle");
                    if (str10 == null) {
                        str10 = "";
                    }
                    aVar.f374834h = str10;
                    String str11 = (String) map.get(str + ".submitSucToast");
                    if (str11 == null) {
                        str11 = "";
                    }
                    aVar.f374836j = str11;
                    String str12 = (String) map.get(str + ".submitFailedToast");
                    if (str12 == null) {
                        str12 = "";
                    }
                    aVar.f374837k = str12;
                    String str13 = (String) map.get(str + ".cancelSucToast");
                    if (str13 == null) {
                        str13 = "";
                    }
                    aVar.f374838l = str13;
                    String str14 = (String) map.get(str + ".cancelFailedToast");
                    if (str14 == null) {
                        str14 = "";
                    }
                    aVar.f374839m = str14;
                    aVar.f374840n = x8.E1((String) map.get(str + ".expiredTime"));
                    String str15 = (String) map.get(str + ".expiredBtnTitle");
                    if (str15 == null) {
                        str15 = "";
                    }
                    aVar.f374841o = str15;
                    aVar.f374842p = x8.D1((String) map.get(str + ".requestPhoneNumber"), 0);
                    String str16 = (String) map.get(str + ".phoneNumberRequestName");
                    if (str16 == null) {
                        str16 = "";
                    }
                    aVar.f374843q = str16;
                    String str17 = (String) map.get(str + ".phoneNumberRequestIcon");
                    if (str17 != null) {
                        str3 = str17;
                    }
                    aVar.f374844r = str3;
                    SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAppointmentInfo");
                    return aVar;
                }
            } catch (Throwable unused) {
                m2.e("AdAppointmentInfo", "parse the update info failed!!", null);
                SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAppointmentInfo");
                return null;
            }
        }
        SnsMethodCalculate.markEndTimeMs("parse", "com.tencent.mm.plugin.sns.ad.adxml.AdAppointmentInfo");
        return null;
    }
}
