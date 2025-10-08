package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class VoiceToTextChatInterfaceStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58775d;

    /* renamed from: e, reason: collision with root package name */
    public String f58776e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58777f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f58778g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f58779h;

    @Override // ql3.a
    public int g() {
        return 28807;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58775d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58776e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58777f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58778g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58779h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f58775d);
        stringBuffer.append("\r\ntips:");
        stringBuffer.append(this.f58776e);
        stringBuffer.append("\r\nhasreddot:");
        stringBuffer.append(this.f58777f);
        stringBuffer.append("\r\nreddottype:");
        stringBuffer.append(this.f58778g);
        stringBuffer.append("\r\nwxkbInstalled:");
        stringBuffer.append(this.f58779h);
        return stringBuffer.toString();
    }
}
