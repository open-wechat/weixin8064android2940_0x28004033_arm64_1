package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class widgetPreloadActionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f60312d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f60313e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f60314f = "";

    @Override // ql3.a
    public int g() {
        return 15778;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60312d);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f60313e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60314f);
        stringBuffer.append(",0,0,0,0");
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appid:");
        stringBuffer.append(this.f60312d);
        stringBuffer.append("\r\nappVersion:0\r\npkgMd5:");
        stringBuffer.append(this.f60313e);
        stringBuffer.append("\r\ndownloadUrl:");
        stringBuffer.append(this.f60314f);
        stringBuffer.append("\r\nisSuccess:0\r\ntimeCostInMs:0\r\ntimeStampInMs:0\r\ntotalLen:0");
        return stringBuffer.toString();
    }
}
