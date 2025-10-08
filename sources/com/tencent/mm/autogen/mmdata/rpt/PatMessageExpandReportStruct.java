package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class PatMessageExpandReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f56921d;

    /* renamed from: e, reason: collision with root package name */
    public String f56922e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f56923f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f56924g;

    @Override // ql3.a
    public int g() {
        return 19963;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56921d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56922e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56923f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56924g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f56921d);
        stringBuffer.append("\r\nUsername:");
        stringBuffer.append(this.f56922e);
        stringBuffer.append("\r\nChatUsername:");
        stringBuffer.append(this.f56923f);
        stringBuffer.append("\r\nMessageCount:");
        stringBuffer.append(this.f56924g);
        return stringBuffer.toString();
    }
}
