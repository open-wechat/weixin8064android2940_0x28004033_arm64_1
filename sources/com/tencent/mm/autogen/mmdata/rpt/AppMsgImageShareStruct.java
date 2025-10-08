package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes14.dex */
public final class AppMsgImageShareStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f52604e;

    /* renamed from: f, reason: collision with root package name */
    public int f52605f;

    /* renamed from: h, reason: collision with root package name */
    public int f52607h;

    /* renamed from: j, reason: collision with root package name */
    public long f52609j;

    /* renamed from: d, reason: collision with root package name */
    public String f52603d = "";

    /* renamed from: g, reason: collision with root package name */
    public String f52606g = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52608i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52610k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52611l = "";

    /* renamed from: m, reason: collision with root package name */
    public String f52612m = "";

    /* renamed from: n, reason: collision with root package name */
    public String f52613n = "";

    /* renamed from: o, reason: collision with root package name */
    public String f52614o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f52615p = "";

    @Override // ql3.a
    public int g() {
        return 30502;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52603d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52604e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52605f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52606g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52607h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52608i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52609j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52610k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52611l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52612m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52613n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52614o);
        stringBuffer.append(",");
        stringBuffer.append(this.f52615p);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Username:");
        stringBuffer.append(this.f52603d);
        stringBuffer.append("\r\nIsSuccess:");
        stringBuffer.append(this.f52604e);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f52605f);
        stringBuffer.append("\r\nChatName:");
        stringBuffer.append(this.f52606g);
        stringBuffer.append("\r\nChatRoomUserCount:");
        stringBuffer.append(this.f52607h);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52608i);
        stringBuffer.append("\r\nShareTimeStamp:");
        stringBuffer.append(this.f52609j);
        stringBuffer.append("\r\nCurrentAppId:");
        stringBuffer.append(this.f52610k);
        stringBuffer.append("\r\nCurrentPath:");
        stringBuffer.append(this.f52611l);
        stringBuffer.append("\r\nImageSrc:");
        stringBuffer.append(this.f52612m);
        stringBuffer.append("\r\nShareAppId:");
        stringBuffer.append(this.f52613n);
        stringBuffer.append("\r\nSharePath:");
        stringBuffer.append(this.f52614o);
        stringBuffer.append("\r\nImageKey:");
        stringBuffer.append(this.f52615p);
        return stringBuffer.toString();
    }
}
