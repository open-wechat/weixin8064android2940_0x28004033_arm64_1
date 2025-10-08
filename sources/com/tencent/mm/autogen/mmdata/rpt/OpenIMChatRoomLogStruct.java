package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class OpenIMChatRoomLogStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56866d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56867e = 0;

    @Override // ql3.a
    public int g() {
        return 15848;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56866d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56867e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("chatRoomUserName:");
        stringBuffer.append(this.f56866d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f56867e);
        return stringBuffer.toString();
    }

    public OpenIMChatRoomLogStruct p(String str) {
        this.f56866d = b("chatRoomUserName", str, true);
        return this;
    }
}
