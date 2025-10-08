package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderFaceVerifyStreamStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public int f53918f;

    /* renamed from: h, reason: collision with root package name */
    public long f53920h;

    /* renamed from: i, reason: collision with root package name */
    public long f53921i;

    /* renamed from: d, reason: collision with root package name */
    public String f53916d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f53917e = "";

    /* renamed from: g, reason: collision with root package name */
    public String f53919g = "";

    @Override // ql3.a
    public int g() {
        return 21113;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53916d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53917e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53918f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53919g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53920h);
        stringBuffer.append(",");
        stringBuffer.append(this.f53921i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("FinderUsrname:");
        stringBuffer.append(this.f53916d);
        stringBuffer.append("\r\nFinderWxAppInfo:");
        stringBuffer.append(this.f53917e);
        stringBuffer.append("\r\nIsPrivate:");
        stringBuffer.append(this.f53918f);
        stringBuffer.append("\r\nFinderSessionId:");
        stringBuffer.append(this.f53919g);
        stringBuffer.append("\r\nActionTimeMs:");
        stringBuffer.append(this.f53920h);
        stringBuffer.append("\r\nActionType:");
        stringBuffer.append(this.f53921i);
        return stringBuffer.toString();
    }
}
