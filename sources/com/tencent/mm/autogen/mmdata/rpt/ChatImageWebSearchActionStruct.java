package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ChatImageWebSearchActionStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f52908e;

    /* renamed from: f, reason: collision with root package name */
    public int f52909f;

    /* renamed from: g, reason: collision with root package name */
    public int f52910g;

    /* renamed from: j, reason: collision with root package name */
    public int f52913j;

    /* renamed from: n, reason: collision with root package name */
    public int f52917n;

    /* renamed from: d, reason: collision with root package name */
    public String f52907d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f52911h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f52912i = "";

    /* renamed from: k, reason: collision with root package name */
    public String f52914k = "";

    /* renamed from: l, reason: collision with root package name */
    public String f52915l = "";

    /* renamed from: m, reason: collision with root package name */
    public long f52916m = 0;

    /* renamed from: o, reason: collision with root package name */
    public String f52918o = "";

    @Override // ql3.a
    public int g() {
        return 20511;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52907d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52908e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52909f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52910g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52911h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52912i);
        stringBuffer.append(",");
        stringBuffer.append(this.f52913j);
        stringBuffer.append(",");
        stringBuffer.append(this.f52914k);
        stringBuffer.append(",");
        stringBuffer.append(this.f52915l);
        stringBuffer.append(",");
        stringBuffer.append(this.f52916m);
        stringBuffer.append(",");
        stringBuffer.append(this.f52917n);
        stringBuffer.append(",");
        stringBuffer.append(this.f52918o);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("RequestId:");
        stringBuffer.append(this.f52907d);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f52908e);
        stringBuffer.append("\r\nSource:");
        stringBuffer.append(this.f52909f);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f52910g);
        stringBuffer.append("\r\nMsgId:");
        stringBuffer.append(this.f52911h);
        stringBuffer.append("\r\nMsgFromUsername:");
        stringBuffer.append(this.f52912i);
        stringBuffer.append("\r\nChatType:");
        stringBuffer.append(this.f52913j);
        stringBuffer.append("\r\nChatRoomID:");
        stringBuffer.append(this.f52914k);
        stringBuffer.append("\r\nPicMD5:");
        stringBuffer.append(this.f52915l);
        stringBuffer.append("\r\nTimeStampsInMs:");
        stringBuffer.append(this.f52916m);
        stringBuffer.append("\r\nCgiRet:");
        stringBuffer.append(this.f52917n);
        stringBuffer.append("\r\nCgiAction:");
        stringBuffer.append(this.f52918o);
        return stringBuffer.toString();
    }

    public ChatImageWebSearchActionStruct p(String str) {
        this.f52914k = b("ChatRoomID", str, true);
        return this;
    }

    public ChatImageWebSearchActionStruct q(String str) {
        this.f52912i = b("MsgFromUsername", str, true);
        return this;
    }

    public ChatImageWebSearchActionStruct r(String str) {
        this.f52911h = b("MsgId", str, true);
        return this;
    }

    public ChatImageWebSearchActionStruct s(String str) {
        this.f52915l = b("PicMD5", str, true);
        return this;
    }

    public ChatImageWebSearchActionStruct t(String str) {
        this.f52907d = b("RequestId", str, true);
        return this;
    }
}
