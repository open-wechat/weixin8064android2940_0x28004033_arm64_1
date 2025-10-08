package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes.dex */
public final class QRCodeHelloMsgViewReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f56958d;

    @Override // ql3.a
    public int g() {
        return 25609;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56958d);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("action_:");
        stringBuffer.append(this.f56958d);
        return stringBuffer.toString();
    }
}
