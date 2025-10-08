package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class FinderLocationRequestStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f54574d;

    /* renamed from: e, reason: collision with root package name */
    public String f54575e = "";

    @Override // ql3.a
    public int g() {
        return 19954;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f54574d);
        stringBuffer.append(",");
        stringBuffer.append(this.f54575e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f54574d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f54575e);
        return stringBuffer.toString();
    }
}
