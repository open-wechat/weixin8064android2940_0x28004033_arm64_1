package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class ShareMsgClipStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f57424d;

    /* renamed from: e, reason: collision with root package name */
    public int f57425e;

    /* renamed from: f, reason: collision with root package name */
    public int f57426f;

    /* renamed from: g, reason: collision with root package name */
    public int f57427g;

    @Override // ql3.a
    public int g() {
        return 18617;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57424d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57425e);
        stringBuffer.append(",");
        stringBuffer.append(this.f57426f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57427g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("msgId:");
        stringBuffer.append(this.f57424d);
        stringBuffer.append("\r\nselectLen:");
        stringBuffer.append(this.f57425e);
        stringBuffer.append("\r\ntotalLen:");
        stringBuffer.append(this.f57426f);
        stringBuffer.append("\r\nclipLen:");
        stringBuffer.append(this.f57427g);
        return stringBuffer.toString();
    }
}
