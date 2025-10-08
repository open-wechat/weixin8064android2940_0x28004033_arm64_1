package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class AppMsgImageLaunchStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f52585e;

    /* renamed from: f, reason: collision with root package name */
    public int f52586f;

    /* renamed from: h, reason: collision with root package name */
    public int f52588h;

    /* renamed from: j, reason: collision with root package name */
    public long f52590j;

    /* renamed from: k, reason: collision with root package name */
    public int f52591k;

    /* renamed from: d, reason: collision with root package name */
    public String f52584d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52587g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52589i = "";

    /* renamed from: l, reason: collision with root package name */
    public final String f52592l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f52593m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52594n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52595o = "";

    @Override // ql3.a
    public int g() {
        return 30505;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52584d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52585e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52586f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52587g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52588h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52589i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52590j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52591k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52592l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52593m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52594n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52595o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("UserName:");
        stringBuffer.append(this.f52584d);
        stringBuffer.append("\r\nExposeUserUin:");
        stringBuffer.append(this.f52585e);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f52586f);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f52587g);
        stringBuffer.append("\r\nChatRoomUserCount:");
        stringBuffer.append(this.f52588h);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52589i);
        stringBuffer.append("\r\nLaunchTimeStamp:");
        stringBuffer.append(this.f52590j);
        stringBuffer.append("\r\nLaunchScene:");
        stringBuffer.append(this.f52591k);
        stringBuffer.append("\r\nImageSrc:");
        stringBuffer.append(this.f52592l);
        stringBuffer.append("\r\nLaunchAppId:");
        stringBuffer.append(this.f52593m);
        stringBuffer.append("\r\nLaunchPath:");
        stringBuffer.append(this.f52594n);
        stringBuffer.append("\r\nImageKey:");
        stringBuffer.append(this.f52595o);
        return stringBuffer.toString();
    }
}
