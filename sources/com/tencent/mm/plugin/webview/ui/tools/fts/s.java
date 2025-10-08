package com.tencent.mm.plugin.webview.ui.tools.fts;

import com.tencent.mm.autogen.mmdata.rpt.FeatureActionReportStruct;

/* loaded from: classes15.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f174582d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f174583e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f174584f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f174585g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f174586h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ int f174587i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ String f174588m;

    /* renamed from: n, reason: collision with root package name */
    public final /* synthetic */ long f174589n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ String f174590o;

    public s(String str, String str2, String str3, int i16, int i17, int i18, String str4, long j16, String str5) {
        this.f174582d = str;
        this.f174583e = str2;
        this.f174584f = str3;
        this.f174585g = i16;
        this.f174586h = i17;
        this.f174587i = i18;
        this.f174588m = str4;
        this.f174589n = j16;
        this.f174590o = str5;
    }

    @Override // java.lang.Runnable
    public void run() {
        FeatureActionReportStruct featureActionReportStruct = new FeatureActionReportStruct();
        featureActionReportStruct.f53515d = featureActionReportStruct.b("SessionId", this.f174582d, true);
        featureActionReportStruct.f53516e = featureActionReportStruct.b("SearchId", this.f174583e, true);
        featureActionReportStruct.f53517f = featureActionReportStruct.b("RequestId", this.f174584f, true);
        featureActionReportStruct.f53518g = this.f174585g;
        featureActionReportStruct.f53519h = this.f174586h;
        featureActionReportStruct.f53520i = this.f174587i;
        featureActionReportStruct.f53521j = System.currentTimeMillis();
        featureActionReportStruct.f53522k = featureActionReportStruct.b("FeatureInfo", this.f174588m, true);
        featureActionReportStruct.f53525n = this.f174589n;
        featureActionReportStruct.f53526o = featureActionReportStruct.b("ParentSearchId", this.f174590o, true);
        featureActionReportStruct.k();
        mh4.e3.m(featureActionReportStruct);
    }
}
