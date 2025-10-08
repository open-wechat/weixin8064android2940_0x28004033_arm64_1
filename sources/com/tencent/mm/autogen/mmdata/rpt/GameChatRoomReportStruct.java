package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class GameChatRoomReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55485d;

    /* renamed from: e, reason: collision with root package name */
    public long f55486e;

    /* renamed from: f, reason: collision with root package name */
    public long f55487f;

    /* renamed from: g, reason: collision with root package name */
    public long f55488g;

    /* renamed from: h, reason: collision with root package name */
    public long f55489h;

    /* renamed from: i, reason: collision with root package name */
    public long f55490i;

    /* renamed from: j, reason: collision with root package name */
    public long f55491j;

    /* renamed from: m, reason: collision with root package name */
    public long f55494m;

    /* renamed from: q, reason: collision with root package name */
    public long f55498q;

    /* renamed from: s, reason: collision with root package name */
    public long f55500s;

    /* renamed from: t, reason: collision with root package name */
    public int f55501t;

    /* renamed from: v, reason: collision with root package name */
    public long f55503v;

    /* renamed from: k, reason: collision with root package name */
    public String f55492k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f55493l = "";

    /* renamed from: n, reason: collision with root package name */
    public final String f55495n = "";

    /* renamed from: o, reason: collision with root package name */
    public final String f55496o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f55497p = "";

    /* renamed from: r, reason: collision with root package name */
    public String f55499r = "";

    /* renamed from: u, reason: collision with root package name */
    public String f55502u = "";

    @Override // ql3.a
    public int g() {
        return 23070;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55485d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55486e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55487f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55488g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55489h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55490i);
        stringBuffer.append(",");
        stringBuffer.append(this.f55491j);
        stringBuffer.append(",");
        stringBuffer.append(this.f55492k);
        stringBuffer.append(",");
        stringBuffer.append(this.f55493l);
        stringBuffer.append(",");
        stringBuffer.append(this.f55494m);
        stringBuffer.append(",");
        stringBuffer.append(this.f55495n);
        stringBuffer.append(",");
        stringBuffer.append(this.f55496o);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55497p);
        stringBuffer.append(",");
        stringBuffer.append(this.f55498q);
        stringBuffer.append(",");
        stringBuffer.append(this.f55499r);
        stringBuffer.append(",");
        stringBuffer.append(this.f55500s);
        stringBuffer.append(",");
        stringBuffer.append(this.f55501t);
        stringBuffer.append(",");
        stringBuffer.append(this.f55502u);
        stringBuffer.append(",");
        stringBuffer.append(this.f55503v);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SceneID:");
        stringBuffer.append(this.f55485d);
        stringBuffer.append("\r\nUIArea:");
        stringBuffer.append(this.f55486e);
        stringBuffer.append("\r\nPositionID:");
        stringBuffer.append(this.f55487f);
        stringBuffer.append("\r\nActionID:");
        stringBuffer.append(this.f55488g);
        stringBuffer.append("\r\nActionStatus:");
        stringBuffer.append(this.f55489h);
        stringBuffer.append("\r\nSsid:");
        stringBuffer.append(this.f55490i);
        stringBuffer.append("\r\nSourceID:");
        stringBuffer.append(this.f55491j);
        stringBuffer.append("\r\nGameID:");
        stringBuffer.append(this.f55492k);
        stringBuffer.append("\r\nChatroomID:");
        stringBuffer.append(this.f55493l);
        stringBuffer.append("\r\nMessageID:");
        stringBuffer.append(this.f55494m);
        stringBuffer.append("\r\nGameLeval:");
        stringBuffer.append(this.f55495n);
        stringBuffer.append("\r\nGameTitle:");
        stringBuffer.append(this.f55496o);
        stringBuffer.append("\r\nUserState:0\r\nUsername:");
        stringBuffer.append(this.f55497p);
        stringBuffer.append("\r\nStayTime:");
        stringBuffer.append(this.f55498q);
        stringBuffer.append("\r\nExternInfo:");
        stringBuffer.append(this.f55499r);
        stringBuffer.append("\r\nNoticeID:");
        stringBuffer.append(this.f55500s);
        stringBuffer.append("\r\nTalkTab:");
        stringBuffer.append(this.f55501t);
        stringBuffer.append("\r\nsession_id:");
        stringBuffer.append(this.f55502u);
        stringBuffer.append("\r\nclient_timestamp:");
        stringBuffer.append(this.f55503v);
        return stringBuffer.toString();
    }

    public GameChatRoomReportStruct p(String str) {
        this.f55493l = b("ChatroomID", str, true);
        return this;
    }

    public GameChatRoomReportStruct q(String str) {
        this.f55492k = b("GameID", str, true);
        return this;
    }
}
