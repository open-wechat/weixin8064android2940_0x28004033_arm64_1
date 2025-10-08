package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveAnchorLinkMicStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55729d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55730e = "";

    @Override // ql3.a
    public int g() {
        return 19894;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55729d);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f55730e);
        stringBuffer.append(",0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f55729d);
        stringBuffer.append("\r\nliveid:0\r\nwaitCount:0\r\nallowConnect:0\r\naudienceUin:");
        stringBuffer.append(this.f55730e);
        stringBuffer.append("\r\nactionCode:0\r\nlinkCount:0");
        return stringBuffer.toString();
    }
}
