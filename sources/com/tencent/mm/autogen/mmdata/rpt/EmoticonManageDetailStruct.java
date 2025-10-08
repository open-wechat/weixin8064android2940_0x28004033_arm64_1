package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class EmoticonManageDetailStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f53291d;

    /* renamed from: e, reason: collision with root package name */
    public long f53292e;

    /* renamed from: f, reason: collision with root package name */
    public long f53293f;

    /* renamed from: g, reason: collision with root package name */
    public long f53294g;

    /* renamed from: h, reason: collision with root package name */
    public long f53295h;

    @Override // ql3.a
    public int g() {
        return 28449;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53291d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53292e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53293f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53294g);
        stringBuffer.append(",");
        stringBuffer.append(this.f53295h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f53291d);
        stringBuffer.append("\r\nStatus:");
        stringBuffer.append(this.f53292e);
        stringBuffer.append("\r\nEmojiCnt:");
        stringBuffer.append(this.f53293f);
        stringBuffer.append("\r\nLocation:");
        stringBuffer.append(this.f53294g);
        stringBuffer.append("\r\nIfTop:");
        stringBuffer.append(this.f53295h);
        return stringBuffer.toString();
    }
}
