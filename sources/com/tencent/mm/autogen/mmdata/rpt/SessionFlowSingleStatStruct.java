package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class SessionFlowSingleStatStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57358d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57359e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57360f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57361g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57362h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f57363i = "";

    @Override // ql3.a
    public int g() {
        return 16974;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57358d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57359e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57360f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57361g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57362h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57363i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PId:");
        stringBuffer.append(this.f57358d);
        stringBuffer.append("\r\nPName:");
        stringBuffer.append(this.f57359e);
        stringBuffer.append("\r\nSeq:");
        stringBuffer.append(this.f57360f);
        stringBuffer.append("\r\nSubSeq:");
        stringBuffer.append(this.f57361g);
        stringBuffer.append("\r\nSubSeqSum:");
        stringBuffer.append(this.f57362h);
        stringBuffer.append("\r\nDataContent:");
        stringBuffer.append(this.f57363i);
        return stringBuffer.toString();
    }
}
