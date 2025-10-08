package pw3;

import android.content.pm.PackageInfo;
import android.text.TextUtils;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class f extends bv3.s0 {
    public final int A;
    public final int B;
    public String C;
    public int D;
    public String E;
    public String F;

    /* renamed from: a, reason: collision with root package name */
    public final String f331431a;

    /* renamed from: b, reason: collision with root package name */
    public final int f331432b;

    /* renamed from: c, reason: collision with root package name */
    public final int f331433c;

    /* renamed from: d, reason: collision with root package name */
    public int f331434d;

    /* renamed from: e, reason: collision with root package name */
    public final String f331435e;

    /* renamed from: f, reason: collision with root package name */
    public final int f331436f;

    /* renamed from: g, reason: collision with root package name */
    public final float f331437g;

    /* renamed from: h, reason: collision with root package name */
    public final int f331438h;

    /* renamed from: i, reason: collision with root package name */
    public final int f331439i;

    /* renamed from: j, reason: collision with root package name */
    public final String f331440j;

    /* renamed from: k, reason: collision with root package name */
    public final String f331441k;

    /* renamed from: l, reason: collision with root package name */
    public final int f331442l;

    /* renamed from: m, reason: collision with root package name */
    public final String f331443m;

    /* renamed from: n, reason: collision with root package name */
    public String f331444n;

    /* renamed from: o, reason: collision with root package name */
    public final String f331445o;

    /* renamed from: p, reason: collision with root package name */
    public final String f331446p;

    /* renamed from: q, reason: collision with root package name */
    public final String f331447q;

    /* renamed from: r, reason: collision with root package name */
    public final int f331448r;

    /* renamed from: s, reason: collision with root package name */
    public final int f331449s;

    /* renamed from: t, reason: collision with root package name */
    public final int f331450t;

    /* renamed from: u, reason: collision with root package name */
    public final int f331451u;

    /* renamed from: v, reason: collision with root package name */
    public final int f331452v;

    /* renamed from: w, reason: collision with root package name */
    public final int f331453w;

    /* renamed from: x, reason: collision with root package name */
    public final int f331454x;

    /* renamed from: y, reason: collision with root package name */
    public final int f331455y;

    /* renamed from: z, reason: collision with root package name */
    public final int f331456z;

    public f(int i16, int i17, String str, String str2, int i18, String str3, String str4, String str5, String str6, int i19, int i26, int i27, int i28, int i29, int i36, int i37, int i38, int i39, int i46, int i47, d dVar) {
        String str7 = a3.f181961b;
        this.f331431a = str7;
        this.f331432b = x0.F();
        this.f331433c = 2;
        this.f331434d = 8;
        PackageInfo packageInfoA = zc1.b.a(a3.f181960a, str7);
        this.f331435e = packageInfoA != null ? packageInfoA.versionName : "";
        this.f331436f = 1;
        this.f331437g = System.currentTimeMillis();
        this.f331438h = i16;
        this.f331439i = i17;
        this.f331440j = str;
        this.f331441k = str2;
        this.f331442l = i18;
        this.f331443m = str3;
        this.f331445o = str4;
        this.f331446p = str5;
        this.f331447q = str6;
        this.f331448r = i19;
        this.f331449s = i26;
        this.f331450t = i27;
        this.f331451u = i28;
        this.f331452v = i29;
        this.f331453w = i36;
        this.f331454x = i37;
        this.f331455y = i38;
        this.f331456z = i39;
        this.A = i46;
        this.B = i47;
    }

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        try {
            if (!TextUtils.isEmpty(this.F)) {
                jSONObject.putOpt("jsbundle_version", this.F);
            }
            jSONObject.putOpt("pkg", this.f331431a);
            jSONObject.putOpt("ct", Integer.valueOf(this.f331432b));
            jSONObject.putOpt("os", Integer.valueOf(this.f331433c));
            jSONObject.putOpt("sdk_st", Integer.valueOf(this.f331434d));
            jSONObject.putOpt("av", this.f331435e);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        try {
            jSONObject.putOpt("canvasId", this.f331441k);
            jSONObject.putOpt("enterScene", Integer.valueOf(this.f331442l));
            jSONObject.putOpt("adExtInfo", this.f331443m);
            jSONObject.putOpt("reportParams", this.f331444n);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
    }

    public final void c(JSONArray jSONArray) {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        SnsMethodCalculate.markStartTimeMs("toJson", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        try {
            jSONObject = new JSONObject();
            jSONObject.putOpt(TPReportKeys.Common.COMMON_SEQ, Integer.valueOf(this.f331436f));
            jSONObject.putOpt("ts", Float.valueOf(this.f331437g));
            jSONObject.putOpt("ei", Integer.valueOf(this.f331438h));
            jSONObject.putOpt("vl", Integer.valueOf(this.f331439i));
            JSONObject jSONObject2 = new JSONObject();
            b(jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.putOpt("aid", this.f331445o);
            jSONObject3.putOpt("traceid", this.f331446p);
            jSONObject3.putOpt("pid", this.f331447q);
            jSONObject3.putOpt("cost_time", Integer.valueOf(this.f331448r));
            jSONObject3.putOpt("download_scene", Integer.valueOf(this.f331449s));
            jSONObject3.putOpt("actor", Integer.valueOf(this.f331450t));
            jSONObject3.putOpt("act_code", Integer.valueOf(this.f331451u));
            jSONObject3.putOpt("autodownload", Integer.valueOf(this.f331452v));
            jSONObject3.putOpt("dialog_type", Integer.valueOf(this.f331453w));
            jSONObject3.putOpt("deeplink_scene", Integer.valueOf(this.f331454x));
            jSONObject3.putOpt("deeplink_type", Integer.valueOf(this.f331455y));
            jSONObject3.putOpt("wv_progress", Integer.valueOf(this.f331456z));
            jSONObject3.putOpt("lp_type", Integer.valueOf(this.A));
            jSONObject3.putOpt("click_req_type", Integer.valueOf(this.B));
            jSONObject3.putOpt("page_exit_action", this.C);
            jSONObject3.putOpt("origin_error_code", Integer.valueOf(this.D));
            jSONObject3.putOpt("uxinfo", this.f331440j);
            jSONObject3.putOpt("vangogh_id", this.E);
            jSONObject.putOpt("ext", jSONObject2);
            jSONObject.putOpt("biz", jSONObject3);
            SnsMethodCalculate.markEndTimeMs("toJson", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        } catch (Throwable unused) {
            SnsMethodCalculate.markEndTimeMs("toJson", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
            jSONObject = null;
        }
        if (jSONObject != null) {
            jSONArray.put(jSONObject);
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonArray", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        return "sns_ad_conversion_online_report";
    }

    @Override // bv3.s0, bv3.r0
    public String j() {
        JSONObject jSONObject;
        SnsMethodCalculate.markStartTimeMs("getContent", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        try {
            SnsMethodCalculate.markStartTimeMs("baseJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
            try {
                jSONObject = new JSONObject();
                a(jSONObject);
                SnsMethodCalculate.markEndTimeMs("baseJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
            } catch (Throwable unused) {
                SnsMethodCalculate.markEndTimeMs("baseJsonObject", "com.tencent.mm.plugin.sns.ad.utils.SnsAdChannelReporter$StandardAdChannelReportData");
                jSONObject = null;
            }
            if (jSONObject != null) {
                JSONArray jSONArray = new JSONArray();
                c(jSONArray);
                jSONObject.putOpt("events", jSONArray);
                String string = jSONObject.toString();
                SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
                return string;
            }
        } catch (Throwable unused2) {
        }
        SnsMethodCalculate.markEndTimeMs("getContent", "com.tencent.mm.plugin.sns.data.AdConversionOnlineReportData");
        return "";
    }
}
