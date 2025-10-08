package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class SnsFPSReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57625d = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f57626e = 0;

    /* renamed from: f, reason: collision with root package name */
    public int f57627f = 0;

    /* renamed from: g, reason: collision with root package name */
    public int f57628g = 0;

    /* renamed from: h, reason: collision with root package name */
    public int f57629h = 0;

    /* renamed from: i, reason: collision with root package name */
    public int f57630i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f57631j = 0;

    /* renamed from: k, reason: collision with root package name */
    public int f57632k = 0;

    @Override // ql3.a
    public int g() {
        return 22765;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57625d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57626e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57627f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57628g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57629h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57630i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57631j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57632k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FPS:");
        stringBuffer.append(this.f57625d);
        stringBuffer.append("\r\nDeviceLevel:");
        stringBuffer.append(this.f57626e);
        stringBuffer.append("\r\nDropBest:");
        stringBuffer.append(this.f57627f);
        stringBuffer.append("\r\nDropNormal:");
        stringBuffer.append(this.f57628g);
        stringBuffer.append("\r\nDropMiddle:");
        stringBuffer.append(this.f57629h);
        stringBuffer.append("\r\nDropHigh:");
        stringBuffer.append(this.f57630i);
        stringBuffer.append("\r\nDropFrozen:");
        stringBuffer.append(this.f57631j);
        stringBuffer.append("\r\nSensitivity:");
        stringBuffer.append(this.f57632k);
        return stringBuffer.toString();
    }
}
