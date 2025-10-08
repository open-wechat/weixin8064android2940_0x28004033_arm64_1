package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ChatHbClickStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52903d;

    /* renamed from: e, reason: collision with root package name */
    public String f52904e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f52905f;

    /* renamed from: g, reason: collision with root package name */
    public long f52906g;

    @Override // ql3.a
    public int g() {
        return 18869;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52903d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52904e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52905f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52906g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f52903d);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52904e);
        stringBuffer.append("\r\nWeShiCount:");
        stringBuffer.append(this.f52905f);
        stringBuffer.append("\r\nClickTime:");
        stringBuffer.append(this.f52906g);
        return stringBuffer.toString();
    }
}
