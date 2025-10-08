package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAQualityReportStruct extends a {
    public long A;
    public long C;
    public long E;
    public long G;
    public long H;
    public long I;

    /* renamed from: h, reason: collision with root package name */
    public long f59105h;

    /* renamed from: y, reason: collision with root package name */
    public long f59122y;

    /* renamed from: z, reason: collision with root package name */
    public long f59123z;

    /* renamed from: d, reason: collision with root package name */
    public String f59101d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59102e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59103f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f59104g = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f59106i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f59107j = 0;

    /* renamed from: k, reason: collision with root package name */
    public String f59108k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f59109l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f59110m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f59111n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59112o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59113p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f59114q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f59115r = "";

    /* renamed from: s, reason: collision with root package name */
    public String f59116s = "";

    /* renamed from: t, reason: collision with root package name */
    public String f59117t = "";

    /* renamed from: u, reason: collision with root package name */
    public String f59118u = "";

    /* renamed from: v, reason: collision with root package name */
    public long f59119v = 0;

    /* renamed from: w, reason: collision with root package name */
    public String f59120w = "";

    /* renamed from: x, reason: collision with root package name */
    public String f59121x = "";
    public String B = "";
    public String D = "";
    public String F = "";

    @Override // ql3.a
    public int g() {
        return 25465;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59101d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59102e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59103f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59104g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59105h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59106i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59107j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59108k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59109l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59110m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59111n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59112o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59113p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59114q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59115r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59116s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59117t);
        stringBuffer.append(",");
        stringBuffer.append(this.f59118u);
        stringBuffer.append(",");
        stringBuffer.append(this.f59119v);
        stringBuffer.append(",");
        stringBuffer.append(this.f59120w);
        stringBuffer.append(",");
        stringBuffer.append(this.f59121x);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f59122y);
        stringBuffer.append(",");
        stringBuffer.append(this.f59123z);
        stringBuffer.append(",");
        stringBuffer.append(this.A);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.B);
        stringBuffer.append(",");
        stringBuffer.append(this.C);
        stringBuffer.append(",");
        stringBuffer.append(this.D);
        stringBuffer.append(",");
        stringBuffer.append(this.E);
        stringBuffer.append(",");
        stringBuffer.append(this.F);
        stringBuffer.append(",");
        stringBuffer.append(this.G);
        stringBuffer.append(",0,");
        stringBuffer.append(this.H);
        stringBuffer.append(",");
        stringBuffer.append(this.I);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59101d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f59102e);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f59103f);
        stringBuffer.append("\r\nAppServiceType:");
        stringBuffer.append(this.f59104g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59105h);
        stringBuffer.append("\r\nSceneNote:");
        stringBuffer.append(this.f59106i);
        stringBuffer.append("\r\nWeAppVersion:");
        stringBuffer.append(this.f59107j);
        stringBuffer.append("\r\nPublibVersionStr:");
        stringBuffer.append(this.f59108k);
        stringBuffer.append("\r\nNetWorkType:");
        stringBuffer.append(this.f59109l);
        stringBuffer.append("\r\nQualityIssueType:");
        stringBuffer.append(this.f59110m);
        stringBuffer.append("\r\nQualityIssueSubType:");
        stringBuffer.append(this.f59111n);
        stringBuffer.append("\r\nQualityIssueTimeStampInMs:");
        stringBuffer.append(this.f59112o);
        stringBuffer.append("\r\nPageCount:");
        stringBuffer.append(this.f59113p);
        stringBuffer.append("\r\nLastNPagePath:");
        stringBuffer.append(this.f59114q);
        stringBuffer.append("\r\nQualityIssuePageLastError:");
        stringBuffer.append(this.f59115r);
        stringBuffer.append("\r\nQualityIssueServiceLastError:");
        stringBuffer.append(this.f59116s);
        stringBuffer.append("\r\nServiceRuntimeContext:");
        stringBuffer.append(this.f59117t);
        stringBuffer.append("\r\nQualityIssueHappenPagePath:");
        stringBuffer.append(this.f59118u);
        stringBuffer.append("\r\nWhiteScreenDetectThreshold:");
        stringBuffer.append(this.f59119v);
        stringBuffer.append("\r\nAppRouteOpenType:");
        stringBuffer.append(this.f59120w);
        stringBuffer.append("\r\nAppRouteNavId:");
        stringBuffer.append(this.f59121x);
        stringBuffer.append("\r\nCurrentPageRecoverReloaded:0\r\nCurrentPageHasHtmlWeb:");
        stringBuffer.append(this.f59122y);
        stringBuffer.append("\r\nAppRouteStartTimeInMs:");
        stringBuffer.append(this.f59123z);
        stringBuffer.append("\r\nInitReadyReceiveTimeInMs:");
        stringBuffer.append(this.A);
        stringBuffer.append("\r\nRecoverReloadStartTimeInMs:0\r\nRecoverReloadInitReadyReceiveTimeInMs:0\r\nNickName:");
        stringBuffer.append(this.B);
        stringBuffer.append("\r\nInitReadyLastWhiteScreenDetectedTimeInMs:");
        stringBuffer.append(this.C);
        stringBuffer.append("\r\nWhiteScreenHexColor:");
        stringBuffer.append(this.D);
        stringBuffer.append("\r\nWhiteScreenColorRatio:");
        stringBuffer.append(this.E);
        stringBuffer.append("\r\nModalOrToastStr:");
        stringBuffer.append(this.F);
        stringBuffer.append("\r\nIsDisplayingPageSheet:");
        stringBuffer.append(this.G);
        stringBuffer.append("\r\nWhiteScreenDoubleCheckScene:0\r\nIsSkyline:");
        stringBuffer.append(this.H);
        stringBuffer.append("\r\nWhiteScreenDoubleCheckReason:");
        stringBuffer.append(this.I);
        return stringBuffer.toString();
    }
}
