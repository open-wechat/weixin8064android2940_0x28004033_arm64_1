package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WACanvasPerformanceReportStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f58988e;

    /* renamed from: f, reason: collision with root package name */
    public long f58989f;

    /* renamed from: g, reason: collision with root package name */
    public long f58990g;

    /* renamed from: d, reason: collision with root package name */
    public String f58987d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f58991h = "";

    @Override // ql3.a
    public int g() {
        return 23423;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58987d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58988e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58989f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58990g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58991h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f58987d);
        stringBuffer.append("\r\nEventType:");
        stringBuffer.append(this.f58988e);
        stringBuffer.append("\r\nEventTimeStamp:");
        stringBuffer.append(this.f58989f);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f58990g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f58991h);
        return stringBuffer.toString();
    }
}
