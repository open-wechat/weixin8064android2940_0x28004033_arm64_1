package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class StorySnsHeaderExposeStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58046d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f58047e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58048f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f58049g = "";

    /* renamed from: h, reason: collision with root package name */
    public long f58050h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f58051i = 0;

    @Override // ql3.a
    public int g() {
        return 16843;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58046d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58047e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58048f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58049g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58050h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58051i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("EnterObjectId:");
        stringBuffer.append(this.f58046d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f58047e);
        stringBuffer.append("\r\nExposeUinCount:");
        stringBuffer.append(this.f58048f);
        stringBuffer.append("\r\nExposeUinList:");
        stringBuffer.append(this.f58049g);
        stringBuffer.append("\r\nExposeNewVideoCount:");
        stringBuffer.append(this.f58050h);
        stringBuffer.append("\r\nInteractiveUserCount:");
        stringBuffer.append(this.f58051i);
        return stringBuffer.toString();
    }
}
