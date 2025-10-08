package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes8.dex */
public final class WACanvasJSExceptionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f58979d = 0;

    /* renamed from: e, reason: collision with root package name */
    public String f58980e = "";

    /* renamed from: f, reason: collision with root package name */
    public long f58981f = 0;

    /* renamed from: g, reason: collision with root package name */
    public final String f58982g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f58983h = "";

    /* renamed from: i, reason: collision with root package name */
    public String f58984i = "";

    /* renamed from: j, reason: collision with root package name */
    public final String f58985j = "";

    /* renamed from: k, reason: collision with root package name */
    public final String f58986k = "";

    @Override // ql3.a
    public int g() {
        return 23410;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58979d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58980e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58981f);
        stringBuffer.append(",");
        stringBuffer.append(this.f58982g);
        stringBuffer.append(",");
        stringBuffer.append(this.f58983h);
        stringBuffer.append(",");
        stringBuffer.append(this.f58984i);
        stringBuffer.append(",");
        stringBuffer.append(this.f58985j);
        stringBuffer.append(",0,0,0,");
        stringBuffer.append(this.f58986k);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("BizType:");
        stringBuffer.append(this.f58979d);
        stringBuffer.append("\r\nAppId:");
        stringBuffer.append(this.f58980e);
        stringBuffer.append("\r\nErrorType:");
        stringBuffer.append(this.f58981f);
        stringBuffer.append("\r\nErrorName:");
        stringBuffer.append(this.f58982g);
        stringBuffer.append("\r\nErrorStack:");
        stringBuffer.append(this.f58983h);
        stringBuffer.append("\r\nErrorMessage:");
        stringBuffer.append(this.f58984i);
        stringBuffer.append("\r\nLibVersion:");
        stringBuffer.append(this.f58985j);
        stringBuffer.append("\r\nLibBuildTime:0\r\nJsVMType:0\r\nIsMainContext:0\r\nContextName:");
        stringBuffer.append(this.f58986k);
        return stringBuffer.toString();
    }
}
