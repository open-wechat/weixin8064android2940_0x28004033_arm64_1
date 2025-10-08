package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MsgRefactorReportStruct extends a {

    /* renamed from: g, reason: collision with root package name */
    public int f56374g;

    /* renamed from: i, reason: collision with root package name */
    public long f56376i;

    /* renamed from: j, reason: collision with root package name */
    public long f56377j;

    /* renamed from: n, reason: collision with root package name */
    public int f56381n;

    /* renamed from: o, reason: collision with root package name */
    public int f56382o;

    /* renamed from: p, reason: collision with root package name */
    public int f56383p;

    /* renamed from: d, reason: collision with root package name */
    public String f56371d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56372e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56373f = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56375h = "";

    /* renamed from: k, reason: collision with root package name */
    public String f56378k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f56379l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f56380m = "";

    @Override // ql3.a
    public int g() {
        return 34985;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56371d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56372e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56373f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56374g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56375h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56376i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56377j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56378k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56379l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56380m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56381n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56382o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56383p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("innerType:");
        stringBuffer.append(this.f56371d);
        stringBuffer.append("\r\nwholeStack:");
        stringBuffer.append(this.f56372e);
        stringBuffer.append("\r\nrevision:");
        stringBuffer.append(this.f56373f);
        stringBuffer.append("\r\nmsgType:");
        stringBuffer.append(this.f56374g);
        stringBuffer.append("\r\nmsgTalker:");
        stringBuffer.append(this.f56375h);
        stringBuffer.append("\r\nmsgId:");
        stringBuffer.append(this.f56376i);
        stringBuffer.append("\r\nmsgSvrId:");
        stringBuffer.append(this.f56377j);
        stringBuffer.append("\r\nstr1:");
        stringBuffer.append(this.f56378k);
        stringBuffer.append("\r\nstr2:");
        stringBuffer.append(this.f56379l);
        stringBuffer.append("\r\nstr3:");
        stringBuffer.append(this.f56380m);
        stringBuffer.append("\r\nint1:");
        stringBuffer.append(this.f56381n);
        stringBuffer.append("\r\nint2:");
        stringBuffer.append(this.f56382o);
        stringBuffer.append("\r\nint3:");
        stringBuffer.append(this.f56383p);
        return stringBuffer.toString();
    }

    public MsgRefactorReportStruct p(String str) {
        this.f56371d = b("innerType", str, true);
        return this;
    }

    public MsgRefactorReportStruct q(String str) {
        this.f56373f = b("revision", str, true);
        return this;
    }

    public MsgRefactorReportStruct r(String str) {
        this.f56378k = b("str1", str, true);
        return this;
    }

    public MsgRefactorReportStruct s(String str) {
        this.f56372e = b("wholeStack", str, true);
        return this;
    }
}
