package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WAAfterCloseGuideReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f58954d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f58955e;

    /* renamed from: f, reason: collision with root package name */
    public long f58956f;

    @Override // ql3.a
    public int g() {
        return 31563;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f58954d);
        stringBuffer.append(",");
        stringBuffer.append(this.f58955e);
        stringBuffer.append(",");
        stringBuffer.append(this.f58956f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("appid:");
        stringBuffer.append(this.f58954d);
        stringBuffer.append("\r\ndialogType:");
        stringBuffer.append(this.f58955e);
        stringBuffer.append("\r\nevent:");
        stringBuffer.append(this.f58956f);
        return stringBuffer.toString();
    }
}
