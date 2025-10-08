package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WCTopicSearchTipActionStruct extends a {

    /* renamed from: e, reason: collision with root package name */
    public int f59247e;

    /* renamed from: g, reason: collision with root package name */
    public int f59249g;

    /* renamed from: h, reason: collision with root package name */
    public int f59250h;

    /* renamed from: d, reason: collision with root package name */
    public String f59246d = "";

    /* renamed from: f, reason: collision with root package name */
    public String f59248f = "";

    /* renamed from: i, reason: collision with root package name */
    public String f59251i = "";

    @Override // ql3.a
    public int g() {
        return 23012;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59246d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59247e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59248f);
        stringBuffer.append(",");
        stringBuffer.append(this.f59249g);
        stringBuffer.append(",");
        stringBuffer.append(this.f59250h);
        stringBuffer.append(",");
        stringBuffer.append(this.f59251i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("requestid:");
        stringBuffer.append(this.f59246d);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f59247e);
        stringBuffer.append("\r\nmessage:");
        stringBuffer.append(this.f59248f);
        stringBuffer.append("\r\nactiontype:");
        stringBuffer.append(this.f59249g);
        stringBuffer.append("\r\npagetype:");
        stringBuffer.append(this.f59250h);
        stringBuffer.append("\r\nappid:");
        stringBuffer.append(this.f59251i);
        return stringBuffer.toString();
    }
}
