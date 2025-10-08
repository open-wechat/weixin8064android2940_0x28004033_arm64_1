package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MuteRoomStayTimeStruct extends a {

    /* renamed from: p, reason: collision with root package name */
    public long f56540p;

    /* renamed from: d, reason: collision with root package name */
    public String f56528d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56529e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f56530f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f56531g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f56532h = 0;

    /* renamed from: i, reason: collision with root package name */
    public long f56533i = 0;

    /* renamed from: j, reason: collision with root package name */
    public long f56534j = 0;

    /* renamed from: k, reason: collision with root package name */
    public long f56535k = 0;

    /* renamed from: l, reason: collision with root package name */
    public String f56536l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f56537m = 0;

    /* renamed from: n, reason: collision with root package name */
    public long f56538n = 0;

    /* renamed from: o, reason: collision with root package name */
    public long f56539o = 0;

    /* renamed from: q, reason: collision with root package name */
    public final String f56541q = "";

    /* renamed from: r, reason: collision with root package name */
    public String f56542r = "";

    @Override // ql3.a
    public int g() {
        return 12077;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56528d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56529e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56530f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56531g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56532h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56533i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56534j);
        stringBuffer.append(",");
        stringBuffer.append(this.f56535k);
        stringBuffer.append(",");
        stringBuffer.append(this.f56536l);
        stringBuffer.append(",");
        stringBuffer.append(this.f56537m);
        stringBuffer.append(",");
        stringBuffer.append(this.f56538n);
        stringBuffer.append(",");
        stringBuffer.append(this.f56539o);
        stringBuffer.append(",");
        stringBuffer.append(this.f56540p);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f56541q);
        stringBuffer.append(",");
        stringBuffer.append(this.f56542r);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatRoomID:");
        stringBuffer.append(this.f56528d);
        stringBuffer.append("\r\nStayTime:");
        stringBuffer.append(this.f56529e);
        stringBuffer.append("\r\nMemberCount:");
        stringBuffer.append(this.f56530f);
        stringBuffer.append("\r\nReceiveMsgCount:");
        stringBuffer.append(this.f56531g);
        stringBuffer.append("\r\nSendMsgCount:");
        stringBuffer.append(this.f56532h);
        stringBuffer.append("\r\nUnReadMsgCount:");
        stringBuffer.append(this.f56533i);
        stringBuffer.append("\r\nUnreadTipStatus:");
        stringBuffer.append(this.f56534j);
        stringBuffer.append("\r\nisMuteRoom:");
        stringBuffer.append(this.f56535k);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f56536l);
        stringBuffer.append("\r\nisRingBlue:");
        stringBuffer.append(this.f56537m);
        stringBuffer.append("\r\nEnterScene:");
        stringBuffer.append(this.f56538n);
        stringBuffer.append("\r\nredType:");
        stringBuffer.append(this.f56539o);
        stringBuffer.append("\r\nInGroupBox:");
        stringBuffer.append(this.f56540p);
        stringBuffer.append("\r\nEnterTimeMs:0\r\nExitTimeMs:0\r\nHasSlideInChatUI:0\r\nHasReachedPrevMsgs:");
        stringBuffer.append(this.f56541q);
        stringBuffer.append("\r\nRedWord:");
        stringBuffer.append(this.f56542r);
        return stringBuffer.toString();
    }
}
