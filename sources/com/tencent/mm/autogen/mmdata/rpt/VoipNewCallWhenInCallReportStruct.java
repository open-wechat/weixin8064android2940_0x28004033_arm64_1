package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class VoipNewCallWhenInCallReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58862d;

    /* renamed from: e, reason: collision with root package name */
    public long f58863e;

    /* renamed from: f, reason: collision with root package name */
    public long f58864f;

    /* renamed from: g, reason: collision with root package name */
    public long f58865g;

    /* renamed from: h, reason: collision with root package name */
    public long f58866h;

    @Override // ql3.a
    public int g() {
        return 27765;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58862d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58863e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58864f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58865g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58866h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomkey:");
        stringBuffer.append(this.f58862d);
        stringBuffer.append("\r\nroomid:");
        stringBuffer.append(this.f58863e);
        stringBuffer.append("\r\nnewroomkey:");
        stringBuffer.append(this.f58864f);
        stringBuffer.append("\r\nnewroomid:");
        stringBuffer.append(this.f58865g);
        stringBuffer.append("\r\naction:");
        stringBuffer.append(this.f58866h);
        return stringBuffer.toString();
    }
}
