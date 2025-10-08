package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class ServiceWidgetSwitchProviderStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57346d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57347e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f57348f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f57349g = "";

    @Override // ql3.a
    public int g() {
        return 15960;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57346d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57347e);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f57348f);
        stringBuffer.append(",");
        stringBuffer.append(this.f57349g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("query:");
        stringBuffer.append(this.f57346d);
        stringBuffer.append("\r\nsessionId:");
        stringBuffer.append(this.f57347e);
        stringBuffer.append("\r\nisChange:0\r\nappidBefore:");
        stringBuffer.append(this.f57348f);
        stringBuffer.append("\r\nappidAfter:");
        stringBuffer.append(this.f57349g);
        return stringBuffer.toString();
    }
}
