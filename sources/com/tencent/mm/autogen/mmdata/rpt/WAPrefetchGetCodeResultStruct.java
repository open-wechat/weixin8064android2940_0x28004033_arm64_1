package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAPrefetchGetCodeResultStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59082d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59083e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59084f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f59085g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f59086h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f59087i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f59088j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f59089k = 0;

    /* renamed from: l, reason: collision with root package name */
    public long f59090l = 0;

    /* renamed from: m, reason: collision with root package name */
    public long f59091m = 0;

    /* renamed from: n, reason: collision with root package name */
    public String f59092n = "";

    @Override // ql3.a
    public int g() {
        return 16636;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59082d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59083e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59084f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59085g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59086h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59087i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59088j);
        stringBuffer.append(",");
        stringBuffer.append(this.f59089k);
        stringBuffer.append(",");
        stringBuffer.append(this.f59090l);
        stringBuffer.append(",");
        stringBuffer.append(this.f59091m);
        stringBuffer.append(",");
        stringBuffer.append(this.f59092n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Username:");
        stringBuffer.append(this.f59082d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f59083e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59084f);
        stringBuffer.append("\r\nIsEncrypt:");
        stringBuffer.append(this.f59085g);
        stringBuffer.append("\r\nNetworkType:");
        stringBuffer.append(this.f59086h);
        stringBuffer.append("\r\nIsSuccess:");
        stringBuffer.append(this.f59087i);
        stringBuffer.append("\r\nRetryCount:");
        stringBuffer.append(this.f59088j);
        stringBuffer.append("\r\nCmdSequence:");
        stringBuffer.append(this.f59089k);
        stringBuffer.append("\r\nReportId:");
        stringBuffer.append(this.f59090l);
        stringBuffer.append("\r\nPackageType:");
        stringBuffer.append(this.f59091m);
        stringBuffer.append("\r\nPackageKey:");
        stringBuffer.append(this.f59092n);
        return stringBuffer.toString();
    }
}
