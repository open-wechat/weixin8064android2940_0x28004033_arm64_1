package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class SessionUBAStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f57384d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57385e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57386f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f57387g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57388h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f57389i = "";

    @Override // ql3.a
    public int g() {
        return 17193;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57384d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57385e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57386f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57387g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57388h);
        stringBuffer.append(",");
        stringBuffer.append(this.f57389i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("PId:");
        stringBuffer.append(this.f57384d);
        stringBuffer.append("\r\nPName:");
        stringBuffer.append(this.f57385e);
        stringBuffer.append("\r\nSeq:");
        stringBuffer.append(this.f57386f);
        stringBuffer.append("\r\nSubSeq:");
        stringBuffer.append(this.f57387g);
        stringBuffer.append("\r\nSubSeqSum:");
        stringBuffer.append(this.f57388h);
        stringBuffer.append("\r\nDataContent:");
        stringBuffer.append(this.f57389i);
        return stringBuffer.toString();
    }
}
