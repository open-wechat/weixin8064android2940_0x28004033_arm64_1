package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class NewPersionalQRCodeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56792d;

    /* renamed from: e, reason: collision with root package name */
    public long f56793e;

    /* renamed from: f, reason: collision with root package name */
    public long f56794f;

    /* renamed from: g, reason: collision with root package name */
    public String f56795g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f56796h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f56797i = "";

    @Override // ql3.a
    public int g() {
        return 27036;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56792d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56793e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56794f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56795g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56796h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56797i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f56792d);
        stringBuffer.append("\r\nActionTS:");
        stringBuffer.append(this.f56793e);
        stringBuffer.append("\r\nPatternId:");
        stringBuffer.append(this.f56794f);
        stringBuffer.append("\r\nQRCodeUrl:");
        stringBuffer.append(this.f56795g);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f56796h);
        stringBuffer.append("\r\nQRCodeUrlWithStyle:");
        stringBuffer.append(this.f56797i);
        return stringBuffer.toString();
    }
}
