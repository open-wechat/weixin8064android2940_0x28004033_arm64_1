package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class MvVideoEditPlayReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56690d;

    /* renamed from: e, reason: collision with root package name */
    public String f56691e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56692f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56693g = "";

    /* renamed from: h, reason: collision with root package name */
    public int f56694h;

    /* renamed from: i, reason: collision with root package name */
    public int f56695i;

    /* renamed from: j, reason: collision with root package name */
    public int f56696j;

    /* renamed from: k, reason: collision with root package name */
    public long f56697k;

    /* renamed from: l, reason: collision with root package name */
    public long f56698l;

    /* renamed from: m, reason: collision with root package name */
    public long f56699m;

    /* renamed from: n, reason: collision with root package name */
    public long f56700n;

    @Override // ql3.a
    public int g() {
        return 22278;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56690d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56691e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56692f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56693g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56694h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56695i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56696j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56697k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56698l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56699m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56700n);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:");
        stringBuffer.append(this.f56690d);
        stringBuffer.append("\r\ncontextId:");
        stringBuffer.append(this.f56691e);
        stringBuffer.append("\r\nmvObjectId:");
        stringBuffer.append(this.f56692f);
        stringBuffer.append("\r\nmvNonceId:");
        stringBuffer.append(this.f56693g);
        stringBuffer.append("\r\nmvIndex:");
        stringBuffer.append(this.f56694h);
        stringBuffer.append("\r\nisChanged:");
        stringBuffer.append(this.f56695i);
        stringBuffer.append("\r\nisLocal:");
        stringBuffer.append(this.f56696j);
        stringBuffer.append("\r\nFirstFrameTime:");
        stringBuffer.append(this.f56697k);
        stringBuffer.append("\r\nWaitCount:");
        stringBuffer.append(this.f56698l);
        stringBuffer.append("\r\nPlayErrType:");
        stringBuffer.append(this.f56699m);
        stringBuffer.append("\r\nPlayErrCode:");
        stringBuffer.append(this.f56700n);
        return stringBuffer.toString();
    }
}
