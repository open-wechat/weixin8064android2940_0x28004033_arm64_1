package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WxImeCommandTokenReportStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f60089f;

    /* renamed from: d, reason: collision with root package name */
    public String f60087d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60088e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f60090g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60091h = "";

    @Override // ql3.a
    public int g() {
        return 29960;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60087d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60088e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60089f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60090g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60091h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("CurrentImePackageName:");
        stringBuffer.append(this.f60087d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f60088e);
        stringBuffer.append("\r\nResult:");
        stringBuffer.append(this.f60089f);
        stringBuffer.append("\r\nToken:");
        stringBuffer.append(this.f60090g);
        stringBuffer.append("\r\nCommandId:");
        stringBuffer.append(this.f60091h);
        return stringBuffer.toString();
    }
}
