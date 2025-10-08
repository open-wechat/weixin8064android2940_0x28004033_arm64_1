package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SolitaireDropReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57914d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57915e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57916f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57917g = 0;

    /* renamed from: h, reason: collision with root package name */
    public String f57918h = "";

    @Override // ql3.a
    public int g() {
        return 18252;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57914d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57915e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57916f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57917g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57918h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f57914d);
        stringBuffer.append("\r\nLaunchUserName:");
        stringBuffer.append(this.f57915e);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f57916f);
        stringBuffer.append("\r\nreason:");
        stringBuffer.append(this.f57917g);
        stringBuffer.append("\r\nIdentifier:");
        stringBuffer.append(this.f57918h);
        return stringBuffer.toString();
    }
}
