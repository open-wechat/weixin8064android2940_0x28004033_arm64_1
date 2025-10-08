package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WeappJsApiScanCodePathErrorStruct extends a {

    /* renamed from: f, reason: collision with root package name */
    public long f60031f;

    /* renamed from: g, reason: collision with root package name */
    public long f60032g;

    /* renamed from: d, reason: collision with root package name */
    public String f60029d = "";

    /* renamed from: e, reason: collision with root package name */
    public String f60030e = "";

    /* renamed from: h, reason: collision with root package name */
    public String f60033h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f60034i = "";

    /* renamed from: j, reason: collision with root package name */
    public String f60035j = "";

    /* renamed from: k, reason: collision with root package name */
    public String f60036k = "";

    @Override // ql3.a
    public int g() {
        return 35155;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60029d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60030e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60031f);
        stringBuffer.append(",");
        stringBuffer.append(this.f60032g);
        stringBuffer.append(",");
        stringBuffer.append(this.f60033h);
        stringBuffer.append(",");
        stringBuffer.append(this.f60034i);
        stringBuffer.append(",");
        stringBuffer.append(this.f60035j);
        stringBuffer.append(",");
        stringBuffer.append(this.f60036k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("AppId:");
        stringBuffer.append(this.f60029d);
        stringBuffer.append("\r\nAppUsername:");
        stringBuffer.append(this.f60030e);
        stringBuffer.append("\r\nAppVersion:");
        stringBuffer.append(this.f60031f);
        stringBuffer.append("\r\nAppVersionType:");
        stringBuffer.append(this.f60032g);
        stringBuffer.append("\r\nInstanceId:");
        stringBuffer.append(this.f60033h);
        stringBuffer.append("\r\ndecodePath:");
        stringBuffer.append(this.f60034i);
        stringBuffer.append("\r\ndoubleDecodePath:");
        stringBuffer.append(this.f60035j);
        stringBuffer.append("\r\nresult:");
        stringBuffer.append(this.f60036k);
        return stringBuffer.toString();
    }
}
