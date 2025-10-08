package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MegaVideoBulletActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56244d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56245e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f56246f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f56247g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56248h = "";

    @Override // ql3.a
    public int g() {
        return 21153;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56244d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56245e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56246f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56247g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56248h);
        stringBuffer.append(",0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Feedid:");
        stringBuffer.append(this.f56244d);
        stringBuffer.append("\r\nLongVideoId:");
        stringBuffer.append(this.f56245e);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f56246f);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f56247g);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f56248h);
        stringBuffer.append("\r\nActiontype:0");
        return stringBuffer.toString();
    }
}
