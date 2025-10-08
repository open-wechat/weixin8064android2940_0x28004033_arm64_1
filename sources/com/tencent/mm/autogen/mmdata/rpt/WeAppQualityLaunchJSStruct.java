package com.tencent.mm.autogen.mmdata.rpt;

import fl.x;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualityLaunchJSStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public x f59611g;

    /* renamed from: s, reason: collision with root package name */
    public long f59623s;

    /* renamed from: t, reason: collision with root package name */
    public long f59624t;

    /* renamed from: d, reason: collision with root package name */
    public String f59608d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59609e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59610f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59612h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59613i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59614j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59615k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59616l = 0;

    /* renamed from: m, reason: collision with root package name */
    public String f59617m = "";

    /* renamed from: n, reason: collision with root package name */
    public long f59618n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59619o = 0;

    /* renamed from: p, reason: collision with root package name */
    public long f59620p = 0;

    /* renamed from: q, reason: collision with root package name */
    public String f59621q = "";

    /* renamed from: r, reason: collision with root package name */
    public long f59622r = 0;

    @Override // ql3.a
    public int g() {
        return 16010;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59608d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59609e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59610f);
        stringBuffer.append(",");
        x xVar = this.f59611g;
        stringBuffer.append(xVar != null ? xVar.f230982d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59612h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59613i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59614j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59615k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59616l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59617m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59618n);
        stringBuffer.append(",");
        stringBuffer.append(this.f59619o);
        stringBuffer.append(",");
        stringBuffer.append(this.f59620p);
        stringBuffer.append(",");
        stringBuffer.append(this.f59621q);
        stringBuffer.append(",");
        stringBuffer.append(this.f59622r);
        stringBuffer.append(",");
        stringBuffer.append(this.f59623s);
        stringBuffer.append(",");
        stringBuffer.append(this.f59624t);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59608d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59609e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59610f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59611g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59612h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59613i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59614j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59615k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59616l);
        stringBuffer.append("\r\npath:");
        stringBuffer.append(this.f59617m);
        stringBuffer.append("\r\nisDownloadCode:");
        stringBuffer.append(this.f59618n);
        stringBuffer.append("\r\nisPatch:");
        stringBuffer.append(this.f59619o);
        stringBuffer.append("\r\nisPreload:");
        stringBuffer.append(this.f59620p);
        stringBuffer.append("\r\nnetworkType:");
        stringBuffer.append(this.f59621q);
        stringBuffer.append("\r\ninitProcess:");
        stringBuffer.append(this.f59622r);
        stringBuffer.append("\r\nrunningState:");
        stringBuffer.append(this.f59623s);
        stringBuffer.append("\r\nlazyCodeLoading:");
        stringBuffer.append(this.f59624t);
        return stringBuffer.toString();
    }
}
