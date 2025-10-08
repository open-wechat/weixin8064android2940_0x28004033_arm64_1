package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class BLEDeviceMonitorStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52654d;

    /* renamed from: g, reason: collision with root package name */
    public long f52657g;

    /* renamed from: m, reason: collision with root package name */
    public long f52663m;

    /* renamed from: e, reason: collision with root package name */
    public String f52655e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f52656f = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f52658h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52659i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f52660j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52661k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52662l = "";

    @Override // ql3.a
    public int g() {
        return 25092;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52654d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52655e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52656f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52657g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52658h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52659i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52660j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52661k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52662l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52663m);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Event:");
        stringBuffer.append(this.f52654d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f52655e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f52656f);
        stringBuffer.append("\r\nAppState:");
        stringBuffer.append(this.f52657g);
        stringBuffer.append("\r\nSn:");
        stringBuffer.append(this.f52658h);
        stringBuffer.append("\r\nBluetoothDeviceid:");
        stringBuffer.append(this.f52659i);
        stringBuffer.append("\r\nEntryPackage:");
        stringBuffer.append(this.f52660j);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52661k);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f52662l);
        stringBuffer.append("\r\nStartErrCode:");
        stringBuffer.append(this.f52663m);
        return stringBuffer.toString();
    }
}
