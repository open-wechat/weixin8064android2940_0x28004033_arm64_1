package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class localSearchWidgetExposureStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60223d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f60224e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f60225f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f60226g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f60227h = "";

    /* renamed from: i, reason: collision with root package name */
    public final String f60228i = "";

    @Override // ql3.a
    public int g() {
        return 16032;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f60223d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60224e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60225f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60226g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60227h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60228i);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("scene:0\r\ncontent:");
        stringBuffer.append(this.f60223d);
        stringBuffer.append("\r\nsearchid:");
        stringBuffer.append(this.f60224e);
        stringBuffer.append("\r\nsessionid:");
        stringBuffer.append(this.f60225f);
        stringBuffer.append("\r\nquery:");
        stringBuffer.append(this.f60226g);
        stringBuffer.append("\r\nresulttype:");
        stringBuffer.append(this.f60227h);
        stringBuffer.append("\r\nresultsubtypelist:");
        stringBuffer.append(this.f60228i);
        return stringBuffer.toString();
    }
}
