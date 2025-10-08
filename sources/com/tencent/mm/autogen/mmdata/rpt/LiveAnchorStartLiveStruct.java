package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveAnchorStartLiveStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55731d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55732e = "";

    @Override // ql3.a
    public int g() {
        return 19890;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f55731d);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f55732e);
        stringBuffer.append(",0,0,0,0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:0\r\nroomid:");
        stringBuffer.append(this.f55731d);
        stringBuffer.append("\r\nrulePop:0\r\nruleCheck:0\r\ntopic:");
        stringBuffer.append(this.f55732e);
        stringBuffer.append("\r\ncustomTopic:0\r\ncameraStatus:0\r\nhorizontalStatus:0\r\nexitType:0\r\nerrcode:0\r\nroomRole:0\r\nroomCount:0");
        return stringBuffer.toString();
    }
}
