package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes9.dex */
public final class WC3DTouchHomeShortCutStruct extends a {

    /* renamed from: d, reason: collision with root package name */
    public long f59131d = 0;

    /* renamed from: e, reason: collision with root package name */
    public long f59132e = 0;

    @Override // ql3.a
    public int g() {
        return 13071;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f59131d);
        stringBuffer.append(",");
        stringBuffer.append(this.f59132e);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("OpType:");
        stringBuffer.append(this.f59131d);
        stringBuffer.append("\r\nSuccess:");
        stringBuffer.append(this.f59132e);
        return stringBuffer.toString();
    }
}
