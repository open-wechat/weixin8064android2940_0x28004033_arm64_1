package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class FTSBuildInfoReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f53361d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f53362e;

    @Override // ql3.a
    public int g() {
        return 31418;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53361d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53362e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f53361d);
        stringBuffer.append("\r\nActionTime:");
        stringBuffer.append(this.f53362e);
        return stringBuffer.toString();
    }
}
