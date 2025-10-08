package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes13.dex */
public final class BrandCreatorProfileOperationStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f52734d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f52735e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f52736f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f52737g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f52738h = 0;

    /* renamed from: i, reason: collision with root package name */
    public String f52739i = "";

    @Override // ql3.a
    public int g() {
        return 33723;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f52734d);
        stringBuffer.append(",");
        stringBuffer.append(this.f52735e);
        stringBuffer.append(",");
        stringBuffer.append(this.f52736f);
        stringBuffer.append(",");
        stringBuffer.append(this.f52737g);
        stringBuffer.append(",");
        stringBuffer.append(this.f52738h);
        stringBuffer.append(",");
        stringBuffer.append(this.f52739i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Bizuin:");
        stringBuffer.append(this.f52734d);
        stringBuffer.append("\r\nMsgid:");
        stringBuffer.append(this.f52735e);
        stringBuffer.append("\r\nIdx:");
        stringBuffer.append(this.f52736f);
        stringBuffer.append("\r\nOptype:");
        stringBuffer.append(this.f52737g);
        stringBuffer.append("\r\nState:");
        stringBuffer.append(this.f52738h);
        stringBuffer.append("\r\nSessionId:");
        stringBuffer.append(this.f52739i);
        return stringBuffer.toString();
    }
}
