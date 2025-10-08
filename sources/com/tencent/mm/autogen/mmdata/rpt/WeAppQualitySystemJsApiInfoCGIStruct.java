package com.tencent.mm.autogen.mmdata.rpt;

import fl.l0;
import fl.m0;
import ql3.a;

/* loaded from: classes8.dex */
public final class WeAppQualitySystemJsApiInfoCGIStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public l0 f59848g;

    /* renamed from: n, reason: collision with root package name */
    public m0 f59855n;

    /* renamed from: d, reason: collision with root package name */
    public String f59845d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59846e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59847f = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59849h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59850i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59851j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59852k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59853l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59854m = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f59856o = 0;

    @Override // ql3.a
    public int g() {
        return 19986;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59845d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59846e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59847f);
        stringBuffer.append(",");
        l0 l0Var = this.f59848g;
        stringBuffer.append(l0Var != null ? l0Var.f230868d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59849h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59850i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59851j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59852k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59853l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59854m);
        stringBuffer.append(",");
        m0 m0Var = this.f59855n;
        stringBuffer.append(m0Var != null ? m0Var.f230881d : -1);
        stringBuffer.append(",");
        stringBuffer.append(this.f59856o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InstanceId:");
        stringBuffer.append(this.f59845d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59846e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59847f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f59848g);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f59849h);
        stringBuffer.append("\r\nCostTimeMs:");
        stringBuffer.append(this.f59850i);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f59851j);
        stringBuffer.append("\r\nStartTimeStampMs:");
        stringBuffer.append(this.f59852k);
        stringBuffer.append("\r\nEndTimeStampMs:");
        stringBuffer.append(this.f59853l);
        stringBuffer.append("\r\nRet:");
        stringBuffer.append(this.f59854m);
        stringBuffer.append("\r\nIsSync:");
        stringBuffer.append(this.f59855n);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59856o);
        return stringBuffer.toString();
    }
}
