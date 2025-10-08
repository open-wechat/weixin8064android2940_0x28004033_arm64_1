package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class WCPayHongBaoRefundClickReportStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59167d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59168e = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f59169f = 0;

    @Override // ql3.a
    public int g() {
        return 17573;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59167d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59168e);
        stringBuffer.append(",");
        stringBuffer.append(this.f59169f);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("clickScene:");
        stringBuffer.append(this.f59167d);
        stringBuffer.append("\r\nswitchWay:");
        stringBuffer.append(this.f59168e);
        stringBuffer.append("\r\nopenFrom:");
        stringBuffer.append(this.f59169f);
        return stringBuffer.toString();
    }
}
