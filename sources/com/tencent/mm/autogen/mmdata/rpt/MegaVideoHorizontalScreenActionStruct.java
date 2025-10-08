package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class MegaVideoHorizontalScreenActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f56256d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f56257e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f56258f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f56259g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f56260h = "";

    @Override // ql3.a
    public int g() {
        return 21151;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56256d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56257e);
        stringBuffer.append(",0,0,");
        stringBuffer.append(this.f56258f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56259g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56260h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Feedid:");
        stringBuffer.append(this.f56256d);
        stringBuffer.append("\r\nLongVideoId:");
        stringBuffer.append(this.f56257e);
        stringBuffer.append("\r\nActionType:0\r\nOutcome:0\r\nsessionid:");
        stringBuffer.append(this.f56258f);
        stringBuffer.append("\r\ncontextid:");
        stringBuffer.append(this.f56259g);
        stringBuffer.append("\r\nClickTabContextId:");
        stringBuffer.append(this.f56260h);
        return stringBuffer.toString();
    }
}
