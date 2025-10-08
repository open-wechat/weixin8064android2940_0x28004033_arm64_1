package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class WowCompliancePopupWindowReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f60084d;

    /* renamed from: e, reason: collision with root package name */
    public long f60085e;

    /* renamed from: f, reason: collision with root package name */
    public long f60086f;

    @Override // ql3.a
    public int g() {
        return 25208;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f60084d);
        stringBuffer.append(",");
        stringBuffer.append(this.f60085e);
        stringBuffer.append(",");
        stringBuffer.append(this.f60086f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action:");
        stringBuffer.append(this.f60084d);
        stringBuffer.append("\r\ntype:");
        stringBuffer.append(this.f60085e);
        stringBuffer.append("\r\nscene:");
        stringBuffer.append(this.f60086f);
        return stringBuffer.toString();
    }
}
