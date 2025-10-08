package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class WCPayResetPwdClickReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59180d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59181e = 0;

    @Override // ql3.a
    public int g() {
        return 15522;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59180d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59181e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReportScene:");
        stringBuffer.append(this.f59180d);
        stringBuffer.append("\r\nResetScece:");
        stringBuffer.append(this.f59181e);
        return stringBuffer.toString();
    }
}
