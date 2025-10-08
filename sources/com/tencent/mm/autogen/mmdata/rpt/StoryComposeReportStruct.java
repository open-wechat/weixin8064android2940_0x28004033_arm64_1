package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class StoryComposeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public final String f57946d = "";

    /* renamed from: e, reason: collision with root package name */
    public final String f57947e = "";

    @Override // ql3.a
    public int g() {
        return 16688;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer("0,0,0,0,");
        stringBuffer.append(this.f57946d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57947e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ComposeTime:0\r\nComposeErrorType:0\r\nUploadTime:0\r\nUploadErrorType:0\r\nComposeErrorTypeStr:");
        stringBuffer.append(this.f57946d);
        stringBuffer.append("\r\nUploadErrorTypeStr:");
        stringBuffer.append(this.f57947e);
        return stringBuffer.toString();
    }
}
