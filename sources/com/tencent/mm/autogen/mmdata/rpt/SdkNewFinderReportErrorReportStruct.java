package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class SdkNewFinderReportErrorReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57237d = "";

    @Override // ql3.a
    public int g() {
        return 30513;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,");
        stringBuffer.append(this.f57237d);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ErrorType:0\r\nErrorSource:");
        stringBuffer.append(this.f57237d);
        return stringBuffer.toString();
    }
}
