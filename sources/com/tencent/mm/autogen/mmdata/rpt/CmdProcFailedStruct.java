package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class CmdProcFailedStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52971d;

    /* renamed from: e, reason: collision with root package name */
    public long f52972e;

    /* renamed from: f, reason: collision with root package name */
    public String f52973f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f52974g;

    @Override // ql3.a
    public int g() {
        return 26246;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52971d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52972e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52973f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52974g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("type:");
        stringBuffer.append(this.f52971d);
        stringBuffer.append("\r\nsvrId:");
        stringBuffer.append(this.f52972e);
        stringBuffer.append("\r\ncrash:");
        stringBuffer.append(this.f52973f);
        stringBuffer.append("\r\ncmdId:");
        stringBuffer.append(this.f52974g);
        return stringBuffer.toString();
    }
}
