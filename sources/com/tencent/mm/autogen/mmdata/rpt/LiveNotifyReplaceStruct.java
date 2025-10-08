package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class LiveNotifyReplaceStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55784d;

    /* renamed from: e, reason: collision with root package name */
    public long f55785e;

    /* renamed from: f, reason: collision with root package name */
    public String f55786f = "";

    /* renamed from: g, reason: collision with root package name */
    public String f55787g = "";

    @Override // ql3.a
    public int g() {
        return 22623;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55784d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55785e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55786f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55787g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("NewMsgCount:");
        stringBuffer.append(this.f55784d);
        stringBuffer.append("\r\nUnReadLiveEndCount:");
        stringBuffer.append(this.f55785e);
        stringBuffer.append("\r\nNewTipsIDs:");
        stringBuffer.append(this.f55786f);
        stringBuffer.append("\r\nDeleteTipsIDs:");
        stringBuffer.append(this.f55787g);
        return stringBuffer.toString();
    }
}
