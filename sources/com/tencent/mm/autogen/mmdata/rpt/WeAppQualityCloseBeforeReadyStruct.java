package com.tencent.mm.autogen.mmdata.rpt;

import fl.u;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityCloseBeforeReadyStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public u f59539g;

    /* renamed from: s, reason: collision with root package name */
    public long f59551s;

    /* renamed from: d, reason: collision with root package name */
    public String f59536d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59537e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59538f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59540h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59541i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59542j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59543k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59544l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f59545m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f59546n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59547o = 0;

    /* renamed from: p, reason: collision with root package name */
    public String f59548p = "";

    /* renamed from: q, reason: collision with root package name */
    public long f59549q = 0;

    /* renamed from: r, reason: collision with root package name */
    public long f59550r = 0;

    /* renamed from: t, reason: collision with root package name */
    public long f59552t = 0;

    /* renamed from: u, reason: collision with root package name */
    public long f59553u = 0;

    /* renamed from: v, reason: collision with root package name */
    public long f59554v = 0;

    /* renamed from: w, reason: collision with root package name */
    public long f59555w = 0;

    @Override // ql3.a
    public int g() {
        return 18033;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59536d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59537e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59538f);
        stringBuffer.append(",");
        u uVar = this.f59539g;
        stringBuffer.append(uVar != null ? uVar.f230954d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59540h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59541i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59542j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59543k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59544l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59545m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59546n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59547o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59548p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59549q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59550r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59551s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59552t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59553u);
        stringBuffer.append(",");
        stringBuffer.append(this.f59554v);
        stringBuffer.append(",");
        stringBuffer.append(this.f59555w);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59536d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59537e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59538f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59539g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59540h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59541i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59542j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59543k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59544l);
        stringBuffer.append("\r\nusername:");
        stringBuffer.append(this.f59545m);
        stringBuffer.append("\r\nisDownloadCode:");
        stringBuffer.append(this.f59546n);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59547o);
        stringBuffer.append("\r\nnetworkType:");
        stringBuffer.append(this.f59548p);
        stringBuffer.append("\r\nisContactSync:");
        stringBuffer.append(this.f59549q);
        stringBuffer.append("\r\nisLaunchSync:");
        stringBuffer.append(this.f59550r);
        stringBuffer.append("\r\nphase:");
        stringBuffer.append(this.f59551s);
        stringBuffer.append("\r\nshowAd:");
        stringBuffer.append(this.f59552t);
        stringBuffer.append("\r\ncheckShowAdTimeThreshold:");
        stringBuffer.append(this.f59553u);
        stringBuffer.append("\r\nisCheckJsApiInfoSync:");
        stringBuffer.append(this.f59554v);
        stringBuffer.append("\r\nisCheckAppidABTestInfoSync:");
        stringBuffer.append(this.f59555w);
        return stringBuffer.toString();
    }
}
