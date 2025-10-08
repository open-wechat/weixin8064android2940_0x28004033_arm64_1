package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class DeviceIdChangeStatStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53061d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53062e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53063f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53064g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f53065h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f53066i = "";

    @Override // ql3.a
    public int g() {
        return 28619;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53061d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53062e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53063f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53064g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53065h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53066i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PreFirstInstallTime:");
        stringBuffer.append(this.f53061d);
        stringBuffer.append("\r\nCurFirstInstallTime:");
        stringBuffer.append(this.f53062e);
        stringBuffer.append("\r\nPreAndroidId:");
        stringBuffer.append(this.f53063f);
        stringBuffer.append("\r\nCurAndroidId:");
        stringBuffer.append(this.f53064g);
        stringBuffer.append("\r\nPreDeviceModel:");
        stringBuffer.append(this.f53065h);
        stringBuffer.append("\r\nCurDeviceModel:");
        stringBuffer.append(this.f53066i);
        return stringBuffer.toString();
    }
}
