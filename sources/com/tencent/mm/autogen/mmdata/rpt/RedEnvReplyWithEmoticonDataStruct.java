package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class RedEnvReplyWithEmoticonDataStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57014d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f57015e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f57016f = 0;

    @Override // ql3.a
    public int g() {
        return 16872;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57014d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57015e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57016f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SendScene:");
        stringBuffer.append(this.f57014d);
        stringBuffer.append("\r\nemoticonMd5:");
        stringBuffer.append(this.f57015e);
        stringBuffer.append("\r\nhasTxt:");
        stringBuffer.append(this.f57016f);
        return stringBuffer.toString();
    }
}
