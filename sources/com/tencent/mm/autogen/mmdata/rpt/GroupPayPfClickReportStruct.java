package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class GroupPayPfClickReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f55559d = 0;

    @Override // ql3.a
    public int g() {
        return 18526;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f55559d);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("reportScene:");
        stringBuffer.append(this.f55559d);
        return stringBuffer.toString();
    }
}
