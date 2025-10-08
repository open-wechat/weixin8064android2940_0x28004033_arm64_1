package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes2.dex */
public final class FinderLbsCardActionReportStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public long f54169g;

    /* renamed from: h, reason: collision with root package name */
    public long f54170h;

    /* renamed from: i, reason: collision with root package name */
    public long f54171i;

    /* renamed from: k, reason: collision with root package name */
    public long f54173k;

    /* renamed from: n, reason: collision with root package name */
    public long f54176n;

    /* renamed from: d, reason: collision with root package name */
    public String f54166d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f54167e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f54168f = "";

    /* renamed from: j, reason: collision with root package name */
    public String f54172j = "";

    /* renamed from: l, reason: collision with root package name */
    public String f54174l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f54175m = "";

    /* renamed from: o, reason: collision with root package name */
    public String f54177o = "";

    @Override // ql3.a
    public int g() {
        return 21564;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54166d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54167e);
        stringBuffer.append(",");
        stringBuffer.append(this.f54168f);
        stringBuffer.append(",");
        stringBuffer.append(this.f54169g);
        stringBuffer.append(",");
        stringBuffer.append(this.f54170h);
        stringBuffer.append(",");
        stringBuffer.append(this.f54171i);
        stringBuffer.append(",");
        stringBuffer.append(this.f54172j);
        stringBuffer.append(",");
        stringBuffer.append(this.f54173k);
        stringBuffer.append(",");
        stringBuffer.append(this.f54174l);
        stringBuffer.append(",");
        stringBuffer.append(this.f54175m);
        stringBuffer.append(",");
        stringBuffer.append(this.f54176n);
        stringBuffer.append(",");
        stringBuffer.append(this.f54177o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Sessionid:");
        stringBuffer.append(this.f54166d);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f54167e);
        stringBuffer.append("\r\nclickTabContextId:");
        stringBuffer.append(this.f54168f);
        stringBuffer.append("\r\nrefreshTime:");
        stringBuffer.append(this.f54169g);
        stringBuffer.append("\r\nclickType:");
        stringBuffer.append(this.f54170h);
        stringBuffer.append("\r\nclickTime:");
        stringBuffer.append(this.f54171i);
        stringBuffer.append("\r\ncardid:");
        stringBuffer.append(this.f54172j);
        stringBuffer.append("\r\ncardIcon:");
        stringBuffer.append(this.f54173k);
        stringBuffer.append("\r\ncardTag:");
        stringBuffer.append(this.f54174l);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f54175m);
        stringBuffer.append("\r\nfeedIndex:");
        stringBuffer.append(this.f54176n);
        stringBuffer.append("\r\nSessionBuffer:");
        stringBuffer.append(this.f54177o);
        return stringBuffer.toString();
    }
}
