package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes3.dex */
public final class WCPayUnderAgeActionReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59195d = 0;

    @Override // ql3.a
    public int g() {
        return 18278;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59195d);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("Action:");
        stringBuffer.append(this.f59195d);
        return stringBuffer.toString();
    }
}
