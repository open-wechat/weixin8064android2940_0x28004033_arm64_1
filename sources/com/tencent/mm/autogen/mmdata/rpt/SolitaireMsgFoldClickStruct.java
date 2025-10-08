package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SolitaireMsgFoldClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57925d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57926e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f57927f = "";

    /* renamed from: g, reason: collision with root package name */
    public long f57928g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f57929h = 0;

    @Override // ql3.a
    public int g() {
        return 19964;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57925d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57926e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57927f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57928g);
        stringBuffer.append(",");
        stringBuffer.append(this.f57929h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f57925d);
        stringBuffer.append("\r\nSessionID:");
        stringBuffer.append(this.f57926e);
        stringBuffer.append("\r\nIdentifier:");
        stringBuffer.append(this.f57927f);
        stringBuffer.append("\r\nDisplayCount:");
        stringBuffer.append(this.f57928g);
        stringBuffer.append("\r\nHideCount:");
        stringBuffer.append(this.f57929h);
        return stringBuffer.toString();
    }
}
