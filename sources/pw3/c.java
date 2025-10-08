package pw3;

import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class c {

    /* renamed from: a, reason: collision with root package name */
    public final String f331387a;

    /* renamed from: b, reason: collision with root package name */
    public final String f331388b;

    /* renamed from: c, reason: collision with root package name */
    public final int f331389c;

    /* renamed from: d, reason: collision with root package name */
    public final String f331390d;

    /* renamed from: e, reason: collision with root package name */
    public String f331391e;

    /* renamed from: f, reason: collision with root package name */
    public final String f331392f;

    /* renamed from: g, reason: collision with root package name */
    public final String f331393g;

    /* renamed from: h, reason: collision with root package name */
    public final String f331394h;

    /* renamed from: i, reason: collision with root package name */
    public int f331395i;

    /* renamed from: j, reason: collision with root package name */
    public int f331396j;

    /* renamed from: k, reason: collision with root package name */
    public int f331397k;

    /* renamed from: l, reason: collision with root package name */
    public final int f331398l;

    /* renamed from: m, reason: collision with root package name */
    public int f331399m;

    public c(String str, String str2, String str3, String str4, String str5) {
        this.f331387a = "";
        this.f331388b = "";
        this.f331390d = "";
        this.f331391e = "";
        this.f331392f = "";
        this.f331393g = "";
        this.f331394h = "";
        this.f331387a = str;
        this.f331390d = str2;
        this.f331392f = str3;
        this.f331393g = str4;
        this.f331394h = str5;
    }

    public void a(int i16) {
        SnsMethodCalculate.markStartTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        this.f331395i = i16;
        SnsMethodCalculate.markEndTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
    }

    public void b(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDeeplinkScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        this.f331397k = i16;
        SnsMethodCalculate.markEndTimeMs("setDeeplinkScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
    }

    public void c(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDialogType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
        this.f331399m = i16;
        SnsMethodCalculate.markEndTimeMs("setDialogType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineParams");
    }

    public c(String str, String str2, int i16, String str3, String str4, String str5, String str6) {
        this.f331387a = "";
        this.f331388b = "";
        this.f331390d = "";
        this.f331391e = "";
        this.f331392f = "";
        this.f331393g = "";
        this.f331394h = "";
        this.f331387a = str;
        this.f331388b = str2;
        this.f331389c = i16;
        this.f331390d = str3;
        this.f331392f = str4;
        this.f331393g = str5;
        this.f331394h = str6;
    }

    public c(String str, String str2, int i16, String str3, String str4, String str5, String str6, int i17, int i18) {
        this.f331387a = "";
        this.f331388b = "";
        this.f331390d = "";
        this.f331391e = "";
        this.f331392f = "";
        this.f331393g = "";
        this.f331394h = "";
        this.f331387a = str;
        this.f331388b = str2;
        this.f331389c = i16;
        this.f331390d = str3;
        this.f331392f = str4;
        this.f331393g = str5;
        this.f331394h = str6;
        this.f331398l = i17;
        this.f331399m = i18;
    }
}
