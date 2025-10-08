package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class SnsClipPageEntranceExposeReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57573d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57574e;

    @Override // ql3.a
    public int g() {
        return 21183;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57573d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57574e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("sessionid:");
        stringBuffer.append(this.f57573d);
        stringBuffer.append("\r\nexposeType:");
        stringBuffer.append(this.f57574e);
        return stringBuffer.toString();
    }
}
