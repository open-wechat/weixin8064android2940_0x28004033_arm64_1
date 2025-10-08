package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes10.dex */
public final class F2FMoneyRemindStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public int f53357d;

    /* renamed from: e, reason: collision with root package name */
    public String f53358e = "";

    /* renamed from: f, reason: collision with root package name */
    public String f53359f = "";

    /* renamed from: g, reason: collision with root package name */
    public int f53360g = 0;

    @Override // ql3.a
    public int g() {
        return 18885;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f53357d);
        stringBuffer.append(",");
        stringBuffer.append(this.f53358e);
        stringBuffer.append(",");
        stringBuffer.append(this.f53359f);
        stringBuffer.append(",");
        stringBuffer.append(this.f53360g);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("ActionType:");
        stringBuffer.append(this.f53357d);
        stringBuffer.append("\r\nF2FId:");
        stringBuffer.append(this.f53358e);
        stringBuffer.append("\r\nQrCodeId:");
        stringBuffer.append(this.f53359f);
        stringBuffer.append("\r\nTotalAmount:");
        stringBuffer.append(this.f53360g);
        return stringBuffer.toString();
    }
}
