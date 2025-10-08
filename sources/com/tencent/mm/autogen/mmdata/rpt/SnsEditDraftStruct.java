package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsEditDraftStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57620d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57621e = 0;

    @Override // ql3.a
    public int g() {
        return 15988;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57620d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57621e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionId:");
        stringBuffer.append(this.f57620d);
        stringBuffer.append("\r\nClickTimeStampMs:");
        stringBuffer.append(this.f57621e);
        return stringBuffer.toString();
    }

    public SnsEditDraftStruct p() {
        this.f57621e = i();
        return this;
    }

    public SnsEditDraftStruct q(String str) {
        this.f57620d = b("SessionId", str, true);
        return this;
    }
}
