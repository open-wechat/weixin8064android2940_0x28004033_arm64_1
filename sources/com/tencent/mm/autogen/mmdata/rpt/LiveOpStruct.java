package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveOpStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55788d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55789e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55790f = "";

    @Override // ql3.a
    public int g() {
        return 19893;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55788d);
        stringBuffer.append(",0,0,0,0,0,0,0,");
        stringBuffer.append(this.f55789e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55790f);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f55788d);
        stringBuffer.append("\r\nliveid:0\r\naudienceUin:0\r\nliveRole:0\r\nroomRole:0\r\naction:0\r\nactionResult:0\r\nactionTS:0\r\naudienceUserName:");
        stringBuffer.append(this.f55789e);
        stringBuffer.append("\r\nanchorusername:");
        stringBuffer.append(this.f55790f);
        stringBuffer.append("\r\naudiencecount:0");
        return stringBuffer.toString();
    }
}
