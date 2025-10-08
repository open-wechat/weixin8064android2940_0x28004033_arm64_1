package fr3;

import bv3.s0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x8;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public class a extends s0 {

    /* renamed from: a, reason: collision with root package name */
    public String f232961a;

    /* renamed from: b, reason: collision with root package name */
    public String f232962b;

    /* renamed from: c, reason: collision with root package name */
    public String f232963c;

    /* renamed from: d, reason: collision with root package name */
    public String f232964d;

    /* renamed from: e, reason: collision with root package name */
    public String f232965e;

    /* renamed from: f, reason: collision with root package name */
    public int f232966f;

    /* renamed from: g, reason: collision with root package name */
    public int f232967g;

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
        try {
            jSONObject.putOpt("snsid", this.f232961a);
            jSONObject.putOpt("uxinfo", this.f232962b);
            jSONObject.putOpt("adExtInfo", this.f232963c);
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
        try {
            jSONObject.putOpt("finderUsername", this.f232964d);
            jSONObject.putOpt("finderLiveNoticeId", this.f232965e);
            jSONObject.putOpt("result", Integer.valueOf(this.f232966f));
            jSONObject.putOpt(oa.b.SOURCE, Integer.valueOf(this.f232967g));
        } catch (Throwable unused) {
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
    }

    public void c(String str, String str2, String str3, String str4, String str5, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setData", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f232961a = str;
        if (str2 == null) {
            str2 = "";
        }
        this.f232962b = str2;
        if (str3 == null) {
            str3 = "";
        }
        this.f232963c = str3;
        if (str4 == null) {
            str4 = "";
        }
        this.f232964d = str4;
        if (str5 == null) {
            str5 = "";
        }
        this.f232965e = str5;
        this.f232966f = i16;
        this.f232967g = i17;
        SnsMethodCalculate.markEndTimeMs("setData", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.finder.AdFinderLivingNoticeChannel");
        return "sns_ad_finder_live_notice_reserve";
    }
}
