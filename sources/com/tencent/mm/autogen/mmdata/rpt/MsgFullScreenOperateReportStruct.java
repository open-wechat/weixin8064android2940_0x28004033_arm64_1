package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class MsgFullScreenOperateReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56363d;

    /* renamed from: e, reason: collision with root package name */
    public long f56364e;

    /* renamed from: f, reason: collision with root package name */
    public long f56365f;

    @Override // ql3.a
    public int g() {
        return 17560;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56363d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56364e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56365f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ReportType:");
        stringBuffer.append(this.f56363d);
        stringBuffer.append("\r\nMediaType:");
        stringBuffer.append(this.f56364e);
        stringBuffer.append("\r\nScene:");
        stringBuffer.append(this.f56365f);
        return stringBuffer.toString();
    }
}
