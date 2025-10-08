package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderExceptionDetectStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f53886e;

    /* renamed from: d, reason: collision with root package name */
    public String f53885d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53887f = "";

    @Override // ql3.a
    public int g() {
        return 20889;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53885d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53886e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53887f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("InnerVersion:");
        stringBuffer.append(this.f53885d);
        stringBuffer.append("\r\nexceptionType:");
        stringBuffer.append(this.f53886e);
        stringBuffer.append("\r\nexceptionValue:");
        stringBuffer.append(this.f53887f);
        return stringBuffer.toString();
    }
}
