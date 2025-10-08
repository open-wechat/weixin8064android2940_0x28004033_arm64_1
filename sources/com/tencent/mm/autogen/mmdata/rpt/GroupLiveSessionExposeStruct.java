package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class GroupLiveSessionExposeStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public long f55537e;

    /* renamed from: f, reason: collision with root package name */
    public long f55538f;

    /* renamed from: g, reason: collision with root package name */
    public long f55539g;

    /* renamed from: i, reason: collision with root package name */
    public long f55541i;

    /* renamed from: d, reason: collision with root package name */
    public String f55536d = "";

    /* renamed from: h, reason: collision with root package name */
    public String f55540h = "";

    @Override // ql3.a
    public int g() {
        return 21799;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55536d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55537e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55538f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55539g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55540h);
        stringBuffer.append(",");
        stringBuffer.append(this.f55541i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f55536d);
        stringBuffer.append("\r\nReddotType:");
        stringBuffer.append(this.f55537e);
        stringBuffer.append("\r\nAction:");
        stringBuffer.append(this.f55538f);
        stringBuffer.append("\r\nActionTs:");
        stringBuffer.append(this.f55539g);
        stringBuffer.append("\r\nLiveIDList:");
        stringBuffer.append(this.f55540h);
        stringBuffer.append("\r\nChatRoomIsMute:");
        stringBuffer.append(this.f55541i);
        return stringBuffer.toString();
    }
}
