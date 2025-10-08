package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class LiveReplayOpStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55823d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55824e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55825f = "";

    @Override // ql3.a
    public int g() {
        return 19898;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55823d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55824e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55825f);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("roomid:");
        stringBuffer.append(this.f55823d);
        stringBuffer.append("\r\nliveid:0\r\ntopic:");
        stringBuffer.append(this.f55824e);
        stringBuffer.append("\r\nliveusername:");
        stringBuffer.append(this.f55825f);
        stringBuffer.append("\r\nliveRole:0\r\nroomRole:0\r\nwholeTime:0\r\nviewTime:0");
        return stringBuffer.toString();
    }
}
