package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class AiSessionInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f52365d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f52366e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f52367f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f52368g;

    /* renamed from: h, reason: collision with root package name */
    public long f52369h;

    /* renamed from: i, reason: collision with root package name */
    public long f52370i;

    @Override // ql3.a
    public int g() {
        return 21948;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52365d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52366e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52367f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52368g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52369h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52370i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("lastSessionId:");
        stringBuffer.append(this.f52365d);
        stringBuffer.append("\r\ncurrSessionId:");
        stringBuffer.append(this.f52366e);
        stringBuffer.append("\r\nnextSessionId:");
        stringBuffer.append(this.f52367f);
        stringBuffer.append("\r\ncurrSessionEnterMs:");
        stringBuffer.append(this.f52368g);
        stringBuffer.append("\r\ncurrSessionQuitMs:");
        stringBuffer.append(this.f52369h);
        stringBuffer.append("\r\ncurrSessionStayTime:");
        stringBuffer.append(this.f52370i);
        return stringBuffer.toString();
    }
}
