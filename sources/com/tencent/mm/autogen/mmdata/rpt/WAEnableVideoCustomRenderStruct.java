package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WAEnableVideoCustomRenderStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f59011d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f59012e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f59013f;

    /* renamed from: g, reason: collision with root package name */
    public long f59014g;

    @Override // ql3.a
    public int g() {
        return 33772;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59011d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59012e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59013f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59014g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Appid:");
        stringBuffer.append(this.f59011d);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f59012e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f59013f);
        stringBuffer.append("\r\nDebugMode:");
        stringBuffer.append(this.f59014g);
        return stringBuffer.toString();
    }
}
