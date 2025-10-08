package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class FlutterUnhandledExceptionStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f55369d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f55370e = "";

    /* renamed from: f, reason: collision with root package name */
    public final String f55371f = "";

    /* renamed from: g, reason: collision with root package name */
    public final String f55372g = "";

    /* renamed from: h, reason: collision with root package name */
    public final String f55373h = "";

    @Override // ql3.a
    public int g() {
        return 30204;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55369d);
        stringBuffer.append(",");
        stringBuffer.append(this.f55370e);
        stringBuffer.append(",");
        stringBuffer.append(this.f55371f);
        stringBuffer.append(",");
        stringBuffer.append(this.f55372g);
        stringBuffer.append(",0,");
        stringBuffer.append(this.f55373h);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("StackTrace:");
        stringBuffer.append(this.f55369d);
        stringBuffer.append("\r\nError:");
        stringBuffer.append(this.f55370e);
        stringBuffer.append("\r\nFlutterRevision:");
        stringBuffer.append(this.f55371f);
        stringBuffer.append("\r\nPluginName:");
        stringBuffer.append(this.f55372g);
        stringBuffer.append("\r\nCrashTime:0\r\nPid:");
        stringBuffer.append(this.f55373h);
        return stringBuffer.toString();
    }
}
