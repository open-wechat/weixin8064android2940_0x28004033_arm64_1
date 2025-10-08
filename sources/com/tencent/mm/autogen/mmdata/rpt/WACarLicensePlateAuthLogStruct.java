package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WACarLicensePlateAuthLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58992d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f58993e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f58994f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f58995g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58996h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58997i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f58998j = 0;

    @Override // ql3.a
    public int g() {
        return 23342;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58992d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58993e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58994f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58995g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58996h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58997i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58998j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f58992d);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f58993e);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f58994f);
        stringBuffer.append("\r\nAppType:");
        stringBuffer.append(this.f58995g);
        stringBuffer.append("\r\nCallPageType:");
        stringBuffer.append(this.f58996h);
        stringBuffer.append("\r\nHalfPageOperation:");
        stringBuffer.append(this.f58997i);
        stringBuffer.append("\r\nLicensePlateOperation:");
        stringBuffer.append(this.f58998j);
        return stringBuffer.toString();
    }
}
