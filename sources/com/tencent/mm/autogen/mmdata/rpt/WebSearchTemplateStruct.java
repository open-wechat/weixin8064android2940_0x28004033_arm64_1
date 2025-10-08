package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class WebSearchTemplateStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60037d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f60038e = 0;

    @Override // ql3.a
    public int g() {
        return 17040;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60037d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60038e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Type:");
        stringBuffer.append(this.f60037d);
        stringBuffer.append("\r\nTemplateVersion:");
        stringBuffer.append(this.f60038e);
        return stringBuffer.toString();
    }
}
