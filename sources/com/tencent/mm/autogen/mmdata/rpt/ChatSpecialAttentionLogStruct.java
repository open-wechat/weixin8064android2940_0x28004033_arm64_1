package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class ChatSpecialAttentionLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f52944d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f52945e = "";

    /* renamed from: f, reason: collision with root package name */
    public int f52946f = 0;

    /* renamed from: g, reason: collision with root package name */
    public String f52947g = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52948h = "";

    /* renamed from: i, reason: collision with root package name */
    public int f52949i = 0;

    /* renamed from: j, reason: collision with root package name */
    public int f52950j = 0;

    @Override // ql3.a
    public int g() {
        return 23492;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52944d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52945e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52946f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52947g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52948h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52949i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52950j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f52944d);
        stringBuffer.append("\r\nroomUsername:");
        stringBuffer.append(this.f52945e);
        stringBuffer.append("\r\nListCount:");
        stringBuffer.append(this.f52946f);
        stringBuffer.append("\r\naddList:");
        stringBuffer.append(this.f52947g);
        stringBuffer.append("\r\ndelList:");
        stringBuffer.append(this.f52948h);
        stringBuffer.append("\r\naddCount:");
        stringBuffer.append(this.f52949i);
        stringBuffer.append("\r\ndelCount:");
        stringBuffer.append(this.f52950j);
        return stringBuffer.toString();
    }
}
