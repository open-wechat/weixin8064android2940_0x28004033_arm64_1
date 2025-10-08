package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class SolitaireTipsShowReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public String f57930d = "";

    /* renamed from: e, reason: collision with root package name */
    public long f57931e = 0;

    @Override // ql3.a
    public int g() {
        return 18257;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f57930d);
        stringBuffer.append(",");
        stringBuffer.append(this.f57931e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ChatName:");
        stringBuffer.append(this.f57930d);
        stringBuffer.append("\r\nOperateType:");
        stringBuffer.append(this.f57931e);
        return stringBuffer.toString();
    }
}
