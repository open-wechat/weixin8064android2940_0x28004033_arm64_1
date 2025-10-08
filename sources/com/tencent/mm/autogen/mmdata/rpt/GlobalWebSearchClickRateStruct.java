package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class GlobalWebSearchClickRateStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f55531d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f55532e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f55533f = 0;

    /* renamed from: g, reason: collision with root package name */
    public long f55534g = 0;

    /* renamed from: h, reason: collision with root package name */
    public long f55535h = 0;

    @Override // ql3.a
    public int g() {
        return 12639;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55531d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55532e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55533f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55534g);
        stringBuffer.append(",");
        stringBuffer.append(this.f55535h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Query:");
        stringBuffer.append(this.f55531d);
        stringBuffer.append("\r\nHasWebSearchEntryShown:");
        stringBuffer.append(this.f55532e);
        stringBuffer.append("\r\nClickType:");
        stringBuffer.append(this.f55533f);
        stringBuffer.append("\r\nStyle:");
        stringBuffer.append(this.f55534g);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f55535h);
        return stringBuffer.toString();
    }
}
