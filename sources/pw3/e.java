package pw3;

import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;

/* loaded from: classes4.dex */
public class e {

    /* renamed from: a, reason: collision with root package name */
    public int f331406a;

    /* renamed from: b, reason: collision with root package name */
    public int f331407b = 0;

    /* renamed from: c, reason: collision with root package name */
    public String f331408c;

    /* renamed from: d, reason: collision with root package name */
    public String f331409d;

    /* renamed from: e, reason: collision with root package name */
    public int f331410e;

    /* renamed from: f, reason: collision with root package name */
    public String f331411f;

    /* renamed from: g, reason: collision with root package name */
    public String f331412g;

    /* renamed from: h, reason: collision with root package name */
    public String f331413h;

    /* renamed from: i, reason: collision with root package name */
    public String f331414i;

    /* renamed from: j, reason: collision with root package name */
    public String f331415j;

    /* renamed from: k, reason: collision with root package name */
    public int f331416k;

    /* renamed from: l, reason: collision with root package name */
    public int f331417l;

    /* renamed from: m, reason: collision with root package name */
    public int f331418m;

    /* renamed from: n, reason: collision with root package name */
    public int f331419n;

    /* renamed from: o, reason: collision with root package name */
    public int f331420o;

    /* renamed from: p, reason: collision with root package name */
    public int f331421p;

    /* renamed from: q, reason: collision with root package name */
    public int f331422q;

    /* renamed from: r, reason: collision with root package name */
    public int f331423r;

    /* renamed from: s, reason: collision with root package name */
    public int f331424s;

    /* renamed from: t, reason: collision with root package name */
    public String f331425t;

    /* renamed from: u, reason: collision with root package name */
    public int f331426u;

    /* renamed from: v, reason: collision with root package name */
    public String f331427v;

    /* renamed from: w, reason: collision with root package name */
    public String f331428w;

    public f a() {
        SnsMethodCalculate.markStartTimeMs("buildInstance", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        f fVar = new f(this.f331406a, 1, this.f331408c, this.f331409d, this.f331410e, this.f331411f, this.f331413h, this.f331414i, this.f331415j, this.f331416k, this.f331417l, this.f331418m, this.f331419n, this.f331420o, this.f331421p, this.f331422q, this.f331423r, 0, this.f331424s, 0, null);
        String str = this.f331425t;
        SnsMethodCalculate.markStartTimeMs("access$102", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        fVar.C = str;
        SnsMethodCalculate.markEndTimeMs("access$102", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        int i16 = this.f331426u;
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        fVar.D = i16;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        String str2 = this.f331427v;
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        fVar.E = str2;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        int i17 = this.f331407b;
        if (i17 > 0) {
            SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
            fVar.f331434d = i17;
            SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        }
        if (!TextUtils.isEmpty(this.f331428w)) {
            String str3 = this.f331428w;
            SnsMethodCalculate.markStartTimeMs("access$502", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
            fVar.F = str3;
            SnsMethodCalculate.markEndTimeMs("access$502", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        }
        String str4 = this.f331412g;
        SnsMethodCalculate.markStartTimeMs("access$602", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        fVar.f331444n = str4;
        SnsMethodCalculate.markEndTimeMs("access$602", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        SnsMethodCalculate.markEndTimeMs("buildInstance", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return fVar;
    }

    public e b(int i16) {
        SnsMethodCalculate.markStartTimeMs("setActor", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331418m = i16;
        SnsMethodCalculate.markEndTimeMs("setActor", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e c(String str) {
        SnsMethodCalculate.markStartTimeMs("setAdExtInfo", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331411f = str;
        SnsMethodCalculate.markEndTimeMs("setAdExtInfo", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e d(String str) {
        SnsMethodCalculate.markStartTimeMs("setAdReportParams", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331412g = str;
        SnsMethodCalculate.markEndTimeMs("setAdReportParams", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e e(int i16) {
        SnsMethodCalculate.markStartTimeMs("setAutoDownload", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331420o = i16;
        SnsMethodCalculate.markEndTimeMs("setAutoDownload", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e f(String str) {
        SnsMethodCalculate.markStartTimeMs("setCanvasId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331409d = str;
        SnsMethodCalculate.markEndTimeMs("setCanvasId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e g(int i16) {
        SnsMethodCalculate.markStartTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331416k = i16;
        SnsMethodCalculate.markEndTimeMs("setCostTime", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e h(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDeeplinkScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331422q = i16;
        SnsMethodCalculate.markEndTimeMs("setDeeplinkScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e i(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDeeplinkType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331423r = i16;
        SnsMethodCalculate.markEndTimeMs("setDeeplinkType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e j(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDialogType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331421p = i16;
        SnsMethodCalculate.markEndTimeMs("setDialogType", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e k(int i16) {
        SnsMethodCalculate.markStartTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331417l = i16;
        SnsMethodCalculate.markEndTimeMs("setDownloadScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e l(int i16) {
        SnsMethodCalculate.markStartTimeMs("setEnterScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331410e = i16;
        SnsMethodCalculate.markEndTimeMs("setEnterScene", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e m(int i16) {
        SnsMethodCalculate.markStartTimeMs("setEventId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331406a = i16;
        SnsMethodCalculate.markEndTimeMs("setEventId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e n(String str) {
        SnsMethodCalculate.markStartTimeMs("setTraceId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331414i = str;
        SnsMethodCalculate.markEndTimeMs("setTraceId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e o(String str) {
        SnsMethodCalculate.markStartTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331408c = str;
        SnsMethodCalculate.markEndTimeMs("setUxInfo", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e p(String str) {
        SnsMethodCalculate.markStartTimeMs("setaId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331413h = str;
        SnsMethodCalculate.markEndTimeMs("setaId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }

    public e q(String str) {
        SnsMethodCalculate.markStartTimeMs("setpId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        this.f331415j = str;
        SnsMethodCalculate.markEndTimeMs("setpId", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData$Builder");
        return this;
    }
}
