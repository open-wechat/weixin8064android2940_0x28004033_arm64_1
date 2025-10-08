package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class AppMsgImageExposeStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52573e;

    /* renamed from: f, reason: collision with root package name */
    public int f52574f;

    /* renamed from: h, reason: collision with root package name */
    public int f52576h;

    /* renamed from: j, reason: collision with root package name */
    public long f52578j;

    /* renamed from: k, reason: collision with root package name */
    public int f52579k;

    /* renamed from: d, reason: collision with root package name */
    public String f52572d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52575g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52577i = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f52580l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f52581m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52582n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52583o = "";

    @Override // ql3.a
    public int g() {
        return 30506;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52572d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52573e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52574f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52575g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52576h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52577i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52578j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52579k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52580l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52581m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52582n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52583o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("UserName:");
        stringBuffer.append(this.f52572d);
        stringBuffer.append("\r\nExposeUserUin:");
        stringBuffer.append(this.f52573e);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f52574f);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f52575g);
        stringBuffer.append("\r\nChatRoomUserCount:");
        stringBuffer.append(this.f52576h);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52577i);
        stringBuffer.append("\r\nExposeTimeStamp:");
        stringBuffer.append(this.f52578j);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f52579k);
        stringBuffer.append("\r\nImageSrc:");
        stringBuffer.append(this.f52580l);
        stringBuffer.append("\r\nExposeAppId:");
        stringBuffer.append(this.f52581m);
        stringBuffer.append("\r\nExposePath:");
        stringBuffer.append(this.f52582n);
        stringBuffer.append("\r\nImageKey:");
        stringBuffer.append(this.f52583o);
        return stringBuffer.toString();
    }
}
