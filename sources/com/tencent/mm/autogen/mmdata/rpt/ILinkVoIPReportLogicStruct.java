package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class ILinkVoIPReportLogicStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f55619d;

    /* renamed from: e, reason: collision with root package name */
    public int f55620e;

    /* renamed from: f, reason: collision with root package name */
    public String f55621f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55622g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55623h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f55624i = "";

    /* renamed from: j, reason: collision with root package name */
    public long f55625j;

    @Override // ql3.a
    public int g() {
        return 28500;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55619d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55620e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55621f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55622g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55623h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55624i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55625j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f55619d);
        stringBuffer.append("\r\nroomtype:");
        stringBuffer.append(this.f55620e);
        stringBuffer.append("\r\nbatteryTemperate:");
        stringBuffer.append(this.f55621f);
        stringBuffer.append("\r\ncpuLoadInfo:");
        stringBuffer.append(this.f55622g);
        stringBuffer.append("\r\nmemoryLoadInfo:");
        stringBuffer.append(this.f55623h);
        stringBuffer.append("\r\nbatteryUsage:");
        stringBuffer.append(this.f55624i);
        stringBuffer.append("\r\nroomid_long:");
        stringBuffer.append(this.f55625j);
        return stringBuffer.toString();
    }
}
