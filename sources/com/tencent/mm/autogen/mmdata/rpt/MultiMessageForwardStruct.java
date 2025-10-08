package com.tencent.mm.autogen.mmdata.rpt;

import ql3.a;

/* loaded from: classes7.dex */
public final class MultiMessageForwardStruct extends a {

    /* renamed from: i */
    public long f56439i;

    /* renamed from: d */
    public String f56434d = "";

    /* renamed from: e */
    public long f56435e = 0;

    /* renamed from: f */
    public long f56436f = 2;

    /* renamed from: g */
    public long f56437g = 0;

    /* renamed from: h */
    public String f56438h = "";

    /* renamed from: j */
    public String f56440j = "";

    @Override // ql3.a
    public int g() {
        return 20559;
    }

    @Override // ql3.a
    public String m() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(this.f56434d);
        stringBuffer.append(",");
        stringBuffer.append(this.f56435e);
        stringBuffer.append(",");
        stringBuffer.append(this.f56436f);
        stringBuffer.append(",");
        stringBuffer.append(this.f56437g);
        stringBuffer.append(",");
        stringBuffer.append(this.f56438h);
        stringBuffer.append(",");
        stringBuffer.append(this.f56439i);
        stringBuffer.append(",");
        stringBuffer.append(this.f56440j);
        String string = stringBuffer.toString();
        a(string);
        return string;
    }

    @Override // ql3.a
    public String n() {
        StringBuffer stringBuffer = new StringBuffer("HasConfirmed:");
        stringBuffer.append(this.f56434d);
        stringBuffer.append("\r\nOper:");
        stringBuffer.append(this.f56435e);
        stringBuffer.append("\r\nHasSideNote:");
        stringBuffer.append(this.f56436f);
        stringBuffer.append("\r\nFinalShareCount:");
        stringBuffer.append(this.f56437g);
        stringBuffer.append("\r\nFinalShareCountByType:");
        stringBuffer.append(this.f56438h);
        stringBuffer.append("\r\nForwardScene:");
        stringBuffer.append(this.f56439i);
        stringBuffer.append("\r\nToUsername:");
        stringBuffer.append(this.f56440j);
        return stringBuffer.toString();
    }
}
