package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class GlobalMsgSearchResultClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55527d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f55528e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55529f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55530g = 0;

    @Override // ql3.a
    public int g() {
        return 14756;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55527d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55528e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55529f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55530g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ClickType:");
        stringBuffer.append(this.f55527d);
        stringBuffer.append("\r\nPageType:");
        stringBuffer.append(this.f55528e);
        stringBuffer.append("\r\nShowTalkerEntry:");
        stringBuffer.append(this.f55529f);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f55530g);
        return stringBuffer.toString();
    }
}
