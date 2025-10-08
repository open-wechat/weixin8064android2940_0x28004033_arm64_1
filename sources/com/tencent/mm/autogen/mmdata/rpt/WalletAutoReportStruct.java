package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class WalletAutoReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59277d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f59278e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59279f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f59280g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f59281h = "";

    /* renamed from: i, reason: collision with root package name */
    public long f59282i = 0;

    /* renamed from: j, reason: collision with root package name */
    public String f59283j = "";

    @Override // ql3.a
    public int g() {
        return 24144;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59277d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59278e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59279f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59280g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59281h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59282i);
        stringBuffer.append(",");
        stringBuffer.append(this.f59283j);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("LogType:");
        stringBuffer.append(this.f59277d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f59278e);
        stringBuffer.append("\r\nSequenceId:");
        stringBuffer.append(this.f59279f);
        stringBuffer.append("\r\nURL:");
        stringBuffer.append(this.f59280g);
        stringBuffer.append("\r\nReportTimeStamp:");
        stringBuffer.append(this.f59281h);
        stringBuffer.append("\r\nLogAction:");
        stringBuffer.append(this.f59282i);
        stringBuffer.append("\r\nExtInfo:");
        stringBuffer.append(this.f59283j);
        stringBuffer.append("\r\nscene:0\r\nchannel:0");
        return stringBuffer.toString();
    }
}
