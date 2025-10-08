package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class TipsMsgReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58386d;

    /* renamed from: e, reason: collision with root package name */
    public String f58387e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f58388f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f58389g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58390h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58391i = 0;

    @Override // ql3.a
    public int g() {
        return 30697;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58386d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58387e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58388f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58389g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58390h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58391i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReceiveTime:");
        stringBuffer.append(this.f58386d);
        stringBuffer.append("\r\nAppid:");
        stringBuffer.append(this.f58387e);
        stringBuffer.append("\r\nMsgId:");
        stringBuffer.append(this.f58388f);
        stringBuffer.append("\r\nBusiType:");
        stringBuffer.append(this.f58389g);
        stringBuffer.append("\r\nMsgType:");
        stringBuffer.append(this.f58390h);
        stringBuffer.append("\r\nState:");
        stringBuffer.append(this.f58391i);
        return stringBuffer.toString();
    }
}
