package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class WCMomentsModifyShareScopeExposureReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59147d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59148e = 0;

    /* renamed from: f, reason: collision with root package name */
    public String f59149f = "";

    @Override // ql3.a
    public int g() {
        return 26579;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59147d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59148e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59149f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Scene:");
        stringBuffer.append(this.f59147d);
        stringBuffer.append("\r\nisClickModifiy:");
        stringBuffer.append(this.f59148e);
        stringBuffer.append("\r\nfeedid:");
        stringBuffer.append(this.f59149f);
        return stringBuffer.toString();
    }
}
