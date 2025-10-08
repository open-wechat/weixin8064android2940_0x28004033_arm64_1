package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class RedEnvSendWithEmoticonDataStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57018d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57019e = "";

    @Override // ql3.a
    public int g() {
        return 16868;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57018d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57019e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SendScene:");
        stringBuffer.append(this.f57018d);
        stringBuffer.append("\r\nemoticonMd5:");
        stringBuffer.append(this.f57019e);
        return stringBuffer.toString();
    }
}
