package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes4.dex */
public final class MinishopPluginReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56332d;

    /* renamed from: e, reason: collision with root package name */
    public long f56333e;

    @Override // ql3.a
    public int g() {
        return 21626;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56332d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56333e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OperationObject:");
        stringBuffer.append(this.f56332d);
        stringBuffer.append("\r\nOperationType:");
        stringBuffer.append(this.f56333e);
        return stringBuffer.toString();
    }
}
