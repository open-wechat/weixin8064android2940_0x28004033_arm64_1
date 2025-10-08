package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class MJPublisherSessionStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f55916g;

    /* renamed from: h, reason: collision with root package name */
    public int f55917h;

    /* renamed from: j, reason: collision with root package name */
    public int f55919j;

    /* renamed from: m, reason: collision with root package name */
    public long f55922m;

    /* renamed from: n, reason: collision with root package name */
    public long f55923n;

    /* renamed from: o, reason: collision with root package name */
    public int f55924o;

    /* renamed from: p, reason: collision with root package name */
    public int f55925p;

    /* renamed from: q, reason: collision with root package name */
    public int f55926q;

    /* renamed from: v, reason: collision with root package name */
    public int f55931v;

    /* renamed from: w, reason: collision with root package name */
    public int f55932w;

    /* renamed from: d, reason: collision with root package name */
    public String f55913d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f55914e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f55915f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55918i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f55920k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55921l = "";

    /* renamed from: r, reason: collision with root package name */
    public String f55927r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f55928s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f55929t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f55930u = "";

    /* renamed from: x, reason: collision with root package name */
    public String f55933x = "";

    /* renamed from: y, reason: collision with root package name */
    public String f55934y = "";

    /* renamed from: z, reason: collision with root package name */
    public String f55935z = "";
    public String A = "";
    public String B = "";

    @Override // ql3.a
    public int g() {
        return 29692;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55913d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55914e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55915f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55916g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55917h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55918i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55919j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55920k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55921l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55922m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55923n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55924o);
        stringBuffer.append(",");
        stringBuffer.append(this.f55925p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55926q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55927r);
        stringBuffer.append(",");
        stringBuffer.append(this.f55928s);
        stringBuffer.append(",");
        stringBuffer.append(this.f55929t);
        stringBuffer.append(",");
        stringBuffer.append(this.f55930u);
        stringBuffer.append(",");
        stringBuffer.append(this.f55931v);
        stringBuffer.append(",");
        stringBuffer.append(this.f55932w);
        stringBuffer.append(",");
        stringBuffer.append(this.f55933x);
        stringBuffer.append(",");
        stringBuffer.append(this.f55934y);
        stringBuffer.append(",");
        stringBuffer.append(this.f55935z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",");
        stringBuffer.append(this.B);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PublisherSessionID:");
        stringBuffer.append(this.f55913d);
        stringBuffer.append("\r\nEntryType:");
        stringBuffer.append(this.f55914e);
        stringBuffer.append("\r\nMaasSDKVersion:");
        stringBuffer.append(this.f55915f);
        stringBuffer.append("\r\nBeginTime:");
        stringBuffer.append(this.f55916g);
        stringBuffer.append("\r\nTotalDurationMillis:");
        stringBuffer.append(this.f55917h);
        stringBuffer.append("\r\nEndReason:");
        stringBuffer.append(this.f55918i);
        stringBuffer.append("\r\nValidationCode:");
        stringBuffer.append(this.f55919j);
        stringBuffer.append("\r\nLastViewID:");
        stringBuffer.append(this.f55920k);
        stringBuffer.append("\r\nLastStateID:");
        stringBuffer.append(this.f55921l);
        stringBuffer.append("\r\nVisitedViews:");
        stringBuffer.append(this.f55922m);
        stringBuffer.append("\r\nVisitedStates:");
        stringBuffer.append(this.f55923n);
        stringBuffer.append("\r\nMetricsVersion:");
        stringBuffer.append(this.f55924o);
        stringBuffer.append("\r\nFirstImpressionTimeCostMillis:");
        stringBuffer.append(this.f55925p);
        stringBuffer.append("\r\nTotalDownloadBytes:");
        stringBuffer.append(this.f55926q);
        stringBuffer.append("\r\nSCMetrics:");
        stringBuffer.append(this.f55927r);
        stringBuffer.append("\r\nResultOriginType:");
        stringBuffer.append(this.f55928s);
        stringBuffer.append("\r\nResultInfoMedia:");
        stringBuffer.append(this.f55929t);
        stringBuffer.append("\r\nResultInfoSC:");
        stringBuffer.append(this.f55930u);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f55931v);
        stringBuffer.append("\r\nParentEnterScene:");
        stringBuffer.append(this.f55932w);
        stringBuffer.append("\r\nResultInfoMC:");
        stringBuffer.append(this.f55933x);
        stringBuffer.append("\r\nMCMetrics:");
        stringBuffer.append(this.f55934y);
        stringBuffer.append("\r\nResultInfoMCMaterial:");
        stringBuffer.append(this.f55935z);
        stringBuffer.append("\r\nStartupOptions:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nPostId:");
        stringBuffer.append(this.B);
        return stringBuffer.toString();
    }
}
