package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsWsLoadStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57882d = -1;

    /* renamed from: e, reason: collision with root package name */
    public long f57883e = -1;

    /* renamed from: f, reason: collision with root package name */
    public long f57884f = -1;

    /* renamed from: g, reason: collision with root package name */
    public int f57885g = -1;

    /* renamed from: h, reason: collision with root package name */
    public int f57886h = -1;

    /* renamed from: i, reason: collision with root package name */
    public int f57887i = -1;

    /* renamed from: j, reason: collision with root package name */
    public String f57888j = "";

    @Override // ql3.a
    public int g() {
        return 36016;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57882d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57883e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57884f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57885g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57886h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57887i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57888j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReqStartTimeMs:");
        stringBuffer.append(this.f57882d);
        stringBuffer.append("\r\nReqEndTimeMs:");
        stringBuffer.append(this.f57883e);
        stringBuffer.append("\r\nUserWaitTimeMs:");
        stringBuffer.append(this.f57884f);
        stringBuffer.append("\r\nPageIndex:");
        stringBuffer.append(this.f57885g);
        stringBuffer.append("\r\nReqCount:");
        stringBuffer.append(this.f57886h);
        stringBuffer.append("\r\nRspCount:");
        stringBuffer.append(this.f57887i);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f57888j);
        return stringBuffer.toString();
    }
}
