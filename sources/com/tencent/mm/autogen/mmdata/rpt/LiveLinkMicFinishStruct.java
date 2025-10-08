package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveLinkMicFinishStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55780d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55781e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55782f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f55783g = "";

    @Override // ql3.a
    public int g() {
        return 19895;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55780d);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f55781e);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f55782f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55783g);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f55780d);
        stringBuffer.append("\r\nliveid:0\r\nmicid:0\r\nliveuin:");
        stringBuffer.append(this.f55781e);
        stringBuffer.append("\r\nlastTime:0\r\ncloseRole:0\r\nhasVideo:0\r\nliveusername:");
        stringBuffer.append(this.f55782f);
        stringBuffer.append("\r\nlivemicid:");
        stringBuffer.append(this.f55783g);
        stringBuffer.append("\r\nStartTimeStamp:0\r\nEndTimeStamp:0\r\nStartAudienceUV:0\r\nEndAudienceUV:0");
        return stringBuffer.toString();
    }
}
