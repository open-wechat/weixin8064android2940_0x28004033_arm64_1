package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class WeAppScreenshotForwardExposeClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59961d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59962e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f59963f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f59964g = "";

    @Override // ql3.a
    public int g() {
        return 29454;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59961d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59962e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59963f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59964g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f59961d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f59962e);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f59963f);
        stringBuffer.append("\r\nEnterPath:");
        stringBuffer.append(this.f59964g);
        return stringBuffer.toString();
    }
}
