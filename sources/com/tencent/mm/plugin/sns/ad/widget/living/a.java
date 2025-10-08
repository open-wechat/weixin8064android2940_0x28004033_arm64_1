package com.tencent.mm.plugin.sns.ad.widget.living;

import bv3.s0;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import org.json.JSONObject;

/* loaded from: classes4.dex */
public final class a extends s0 {

    /* renamed from: a, reason: collision with root package name */
    public String f153882a;

    /* renamed from: b, reason: collision with root package name */
    public String f153883b;

    /* renamed from: c, reason: collision with root package name */
    public String f153884c;

    /* renamed from: d, reason: collision with root package name */
    public int f153885d;

    /* renamed from: e, reason: collision with root package name */
    public Long f153886e;

    /* renamed from: f, reason: collision with root package name */
    public Integer f153887f;

    /* renamed from: g, reason: collision with root package name */
    public Long f153888g;

    /* renamed from: h, reason: collision with root package name */
    public Long f153889h;

    /* renamed from: i, reason: collision with root package name */
    public int f153890i;

    /* renamed from: j, reason: collision with root package name */
    public int f153891j;

    /* renamed from: k, reason: collision with root package name */
    public int f153892k;

    /* renamed from: l, reason: collision with root package name */
    public int f153893l;

    /* renamed from: m, reason: collision with root package name */
    public int f153894m;

    @Override // bv3.s0
    public void a(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("snsid", this.f153882a);
            } catch (Throwable unused) {
            }
        }
        if (jSONObject != null) {
            jSONObject.putOpt("uxinfo", this.f153883b);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("adExtInfo", this.f153884c);
        }
        if (jSONObject != null) {
            jSONObject.putOpt(TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, Integer.valueOf(this.f153885d));
        }
        SnsMethodCalculate.markEndTimeMs("fillBaseJsonObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
    }

    @Override // bv3.s0
    public void b(JSONObject jSONObject) {
        SnsMethodCalculate.markStartTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
        if (jSONObject != null) {
            try {
                jSONObject.putOpt("totalPlayTime", this.f153886e);
            } catch (Throwable unused) {
            }
        }
        if (jSONObject != null) {
            jSONObject.putOpt("joinLiveFlag", this.f153887f);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("joinLiveStartTimestamp", this.f153888g);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("joinLiveEndTimestamp", this.f153889h);
        }
        if (jSONObject != null) {
            jSONObject.putOpt("displayType", Integer.valueOf(this.f153890i));
        }
        if (this.f153890i == 1) {
            if (jSONObject != null) {
                jSONObject.putOpt("showFrontImage", Integer.valueOf(this.f153891j));
            }
            if (jSONObject != null) {
                jSONObject.putOpt("showBrandWallpaperImage", Integer.valueOf(this.f153892k));
            }
            if (jSONObject != null) {
                jSONObject.putOpt("horizontalGravity", Integer.valueOf(this.f153893l));
            }
            if (jSONObject != null) {
                jSONObject.putOpt("verticalGravity", Integer.valueOf(this.f153894m));
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillExtJsonObject", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
    }

    @Override // bv3.r0
    public String getChannel() {
        SnsMethodCalculate.markStartTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
        SnsMethodCalculate.markEndTimeMs("getChannel", "com.tencent.mm.plugin.sns.ad.widget.living.AdFinderLiveStreamData");
        return "sns_ad_finder_live_stream_report";
    }
}
