package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SolitaireActiveStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57900d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f57901e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f57902f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f57903g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57904h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f57905i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f57906j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f57907k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f57908l = "";

    @Override // ql3.a
    public int g() {
        return 18244;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57900d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57901e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57902f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57903g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57904h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57905i);
        stringBuffer.append(",");
        stringBuffer.append(this.f57906j);
        stringBuffer.append(",");
        stringBuffer.append(this.f57907k);
        stringBuffer.append(",");
        stringBuffer.append(this.f57908l);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f57900d);
        stringBuffer.append("\r\nLaunchUserName:");
        stringBuffer.append(this.f57901e);
        stringBuffer.append("\r\nMsgUserName:");
        stringBuffer.append(this.f57902f);
        stringBuffer.append("\r\nSessionSvrId:");
        stringBuffer.append(this.f57903g);
        stringBuffer.append("\r\nHasHeader:");
        stringBuffer.append(this.f57904h);
        stringBuffer.append("\r\nHasTail:");
        stringBuffer.append(this.f57905i);
        stringBuffer.append("\r\nHasExample:");
        stringBuffer.append(this.f57906j);
        stringBuffer.append("\r\nActiveScene:");
        stringBuffer.append(this.f57907k);
        stringBuffer.append("\r\nIdentifier:");
        stringBuffer.append(this.f57908l);
        return stringBuffer.toString();
    }
}
