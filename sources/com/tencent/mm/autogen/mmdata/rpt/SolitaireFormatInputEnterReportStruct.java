package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SolitaireFormatInputEnterReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57919d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57920e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f57921f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57922g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57923h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f57924i = "";

    @Override // ql3.a
    public int g() {
        return 18256;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57919d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57920e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57921f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57922g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57923h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57924i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f57919d);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f57920e);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f57921f);
        stringBuffer.append("\r\nExitType:");
        stringBuffer.append(this.f57922g);
        stringBuffer.append("\r\nOperateType:");
        stringBuffer.append(this.f57923h);
        stringBuffer.append("\r\nIdentifier:");
        stringBuffer.append(this.f57924i);
        return stringBuffer.toString();
    }
}
