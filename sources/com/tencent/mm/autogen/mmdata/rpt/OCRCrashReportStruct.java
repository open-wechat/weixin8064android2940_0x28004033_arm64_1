package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class OCRCrashReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f56825d = "";

    @Override // ql3.a
    public int g() {
        return 29649;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56825d);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Path:");
        stringBuffer.append(this.f56825d);
        return stringBuffer.toString();
    }

    public OCRCrashReportStruct p(String str) {
        this.f56825d = b("Path", str, true);
        return this;
    }
}
