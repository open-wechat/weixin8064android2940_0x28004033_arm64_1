package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MegaVideoClickInfoStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56251d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56252e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f56253f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f56254g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56255h = "";

    @Override // ql3.a
    public int g() {
        return 21152;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56251d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56252e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56253f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56254g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56255h);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Feedid:");
        stringBuffer.append(this.f56251d);
        stringBuffer.append("\r\nLongVideoId:");
        stringBuffer.append(this.f56252e);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f56253f);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f56254g);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f56255h);
        stringBuffer.append("\r\nClickType:0\r\nLongvideoLen:0\r\nIsHaveGuide:0\r\nPlayLen:0");
        return stringBuffer.toString();
    }
}
