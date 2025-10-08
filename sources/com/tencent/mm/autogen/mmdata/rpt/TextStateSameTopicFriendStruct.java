package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class TextStateSameTopicFriendStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f58224d = "";

    @Override // ql3.a
    public int g() {
        return 22662;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58224d);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("SessionID:");
        stringBuffer.append(this.f58224d);
        stringBuffer.append("\r\nAction:0\r\nSource:0\r\nHasMoreFriendsButton:0\r\nMoreFriendButtonNum:0");
        return stringBuffer.toString();
    }
}
