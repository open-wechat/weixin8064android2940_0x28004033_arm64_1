package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class OpenimDimissionSucceedStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56896d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f56897e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56898f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f56899g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56900h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f56901i = 0;

    @Override // ql3.a
    public int g() {
        return 19942;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56896d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56897e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56898f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56899g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56900h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56901i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ResignationWorkUsername:");
        stringBuffer.append(this.f56896d);
        stringBuffer.append("\r\nTakeOverWorkUsername:");
        stringBuffer.append(this.f56897e);
        stringBuffer.append("\r\nWorkEnterpriseDescId:");
        stringBuffer.append(this.f56898f);
        stringBuffer.append("\r\nWorkEnterpriseName:");
        stringBuffer.append(this.f56899g);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f56900h);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f56901i);
        return stringBuffer.toString();
    }
}
