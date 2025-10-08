package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class MagicEmojiTriggerStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f56222f;

    /* renamed from: d, reason: collision with root package name */
    public final String f56220d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f56221e = 0;

    /* renamed from: g, reason: collision with root package name */
    public final String f56223g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56224h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f56225i = "";

    @Override // ql3.a
    public int g() {
        return 22135;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f56220d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56221e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56222f);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f56223g);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f56224h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56225i);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Sessionid:0\r\nContent:");
        stringBuffer.append(this.f56220d);
        stringBuffer.append("\r\nType:");
        stringBuffer.append(this.f56221e);
        stringBuffer.append("\r\nNewMessage_Timestamp:");
        stringBuffer.append(this.f56222f);
        stringBuffer.append("\r\nPlay_Start_Timestamp:0\r\nPlay_End_Timestamp:0\r\nToChatName:");
        stringBuffer.append(this.f56223g);
        stringBuffer.append("\r\nIs_Play_Success:0\r\nFail_Reason:0\r\nValid_Period:0\r\nChatSessionid:");
        stringBuffer.append(this.f56224h);
        stringBuffer.append("\r\nemoji_combo:");
        stringBuffer.append(this.f56225i);
        stringBuffer.append("\r\nMsgType:0\r\nAppMsgInnerType:0");
        return stringBuffer.toString();
    }
}
