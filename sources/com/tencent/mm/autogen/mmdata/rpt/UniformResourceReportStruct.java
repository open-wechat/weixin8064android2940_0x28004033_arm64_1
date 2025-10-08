package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class UniformResourceReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58466d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58467e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58468f;

    /* renamed from: g, reason: collision with root package name */
    public long f58469g;

    /* renamed from: h, reason: collision with root package name */
    public long f58470h;

    /* renamed from: i, reason: collision with root package name */
    public int f58471i;

    /* renamed from: j, reason: collision with root package name */
    public int f58472j;

    /* renamed from: k, reason: collision with root package name */
    public int f58473k;

    /* renamed from: l, reason: collision with root package name */
    public long f58474l;

    /* renamed from: m, reason: collision with root package name */
    public int f58475m;

    /* renamed from: n, reason: collision with root package name */
    public long f58476n;

    @Override // ql3.a
    public int g() {
        return 30863;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58466d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58467e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58468f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58469g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58470h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58471i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58472j);
        stringBuffer.append(",");
        stringBuffer.append(this.f58473k);
        stringBuffer.append(",");
        stringBuffer.append(this.f58474l);
        stringBuffer.append(",");
        stringBuffer.append(this.f58475m);
        stringBuffer.append(",");
        stringBuffer.append(this.f58476n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ProjectId:");
        stringBuffer.append(this.f58466d);
        stringBuffer.append("\r\nResourceName:");
        stringBuffer.append(this.f58467e);
        stringBuffer.append("\r\nVersion:");
        stringBuffer.append(this.f58468f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f58469g);
        stringBuffer.append("\r\nState:");
        stringBuffer.append(this.f58470h);
        stringBuffer.append("\r\nErrNo:");
        stringBuffer.append(this.f58471i);
        stringBuffer.append("\r\nErrCode:");
        stringBuffer.append(this.f58472j);
        stringBuffer.append("\r\nDuration:");
        stringBuffer.append(this.f58473k);
        stringBuffer.append("\r\nReportTime:");
        stringBuffer.append(this.f58474l);
        stringBuffer.append("\r\nNetWorkState:");
        stringBuffer.append(this.f58475m);
        stringBuffer.append("\r\nRemoteVersion:");
        stringBuffer.append(this.f58476n);
        return stringBuffer.toString();
    }
}
