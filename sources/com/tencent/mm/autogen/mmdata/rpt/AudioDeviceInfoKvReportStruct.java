package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class AudioDeviceInfoKvReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f52644d;

    /* renamed from: e, reason: collision with root package name */
    public long f52645e;

    @Override // ql3.a
    public int g() {
        return 25192;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52644d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52645e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("DeviceInfo:");
        stringBuffer.append(this.f52644d);
        stringBuffer.append("\r\nUseLast:");
        stringBuffer.append(this.f52645e);
        return stringBuffer.toString();
    }
}
