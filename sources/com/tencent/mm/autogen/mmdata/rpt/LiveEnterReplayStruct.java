package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveEnterReplayStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55748d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55749e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55750f = "";

    @Override // ql3.a
    public int g() {
        return 19897;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55748d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55749e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55750f);
        stringBuffer.append(",0,0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f55748d);
        stringBuffer.append("\r\nliveid:0\r\ntopic:");
        stringBuffer.append(this.f55749e);
        stringBuffer.append("\r\nliveusername:");
        stringBuffer.append(this.f55750f);
        stringBuffer.append("\r\nscene:0\r\nliveRole:0\r\nroomRole:0\r\nreplayStatusEnd:0\r\nreplayStatusBegin:0");
        return stringBuffer.toString();
    }
}
